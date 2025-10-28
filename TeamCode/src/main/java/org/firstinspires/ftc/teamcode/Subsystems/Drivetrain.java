package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareDevice;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.opencv.core.Mat;

public class Drivetrain {
    DcMotor RM;
    DcMotor LM;

    public Drivetrain(HardwareMap hardwareMap){
        LM = hardwareMap.dcMotor.get("Left");
        RM = hardwareMap.dcMotor.get("Right");
    }
    public void run(double y, double rx){
        LM.setPower(y + rx);
        RM.setPower(y - rx);
    }

}
