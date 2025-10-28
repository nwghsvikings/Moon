package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Transfer {
    public enum States {
        RESTING,
        SHOOTING
    }
    States currentState = States.RESTING;
    long timeSnapshot = System.currentTimeMillis();
    long waitTime = 500;
    public void setState(States newState) {
        if (newState == States.SHOOTING && currentState != States.SHOOTING){
            timeSnapshot = System.currentTimeMillis();
        }
        currentState = newState;


    }
    public States getStates()
    {
        return currentState;
    }
    Servo block;
    public Transfer(HardwareMap hardwareMap)
    {
        block=hardwareMap.servo.get("block");
    }
    //Push positions. Block supplementary
    public static double restingPos = 1;
    public static double shootingPos = 0;
    public void run(Telemetry telemetry){
        switch (currentState){
            case RESTING:
                block.setPosition(1-restingPos);
                break;
            case SHOOTING:
                block.setPosition(1-shootingPos);
                if (System.currentTimeMillis() - timeSnapshot > waitTime){
                    currentState = States.RESTING;
                }
                break;
        }
        telemetry.addData("blockPos",block.getPosition());
        telemetry.addData("Transfer State:", currentState);
    }


}
