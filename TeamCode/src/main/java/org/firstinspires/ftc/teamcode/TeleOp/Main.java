package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.FlyWheel;
import org.firstinspires.ftc.teamcode.Subsystems.Transfer;


@TeleOp
public class Main extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        waitForStart();
        Drivetrain drivetrain = new Drivetrain(hardwareMap);
        FlyWheel flyWheel = new FlyWheel(hardwareMap);
        Transfer transfer = new Transfer(hardwareMap);

        if (isStopRequested()) return;
        Gamepad previousGamepad1 = new Gamepad();
        while (opModeIsActive()) {
            double y = -gamepad1.left_stick_y; // Remember, Y stick value is reversed
            double rx = gamepad1.right_stick_x * 1.1; // Counteract imperfect strafing
            boolean RB = gamepad1.right_bumper && !previousGamepad1.right_bumper;
            boolean RT = gamepad1.right_trigger > 0.1 && previousGamepad1.right_trigger < 0.1;
            previousGamepad1.copy(gamepad1);

            if (RB){
                switch (flyWheel.getState()){
                    case OFF:
                        flyWheel.setState(FlyWheel.States.ON);
                        break;
                    case ON:
                        flyWheel.setState(FlyWheel.States.OFF);
                        break;
                }
            }

            if (RT) {
                transfer.setState(Transfer.States.SHOOTING);
            }
            flyWheel.run();
            drivetrain.run(gamepad1.left_stick_y, gamepad1.right_stick_x);
            transfer.run(telemetry);
            telemetry.addData("y",y);
            telemetry.addData("rx",rx);
            telemetry.update();
        }
    }
}