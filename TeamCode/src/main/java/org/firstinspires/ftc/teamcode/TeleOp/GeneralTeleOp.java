package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.intake.FlowerArm;
import org.firstinspires.ftc.teamcode.intake.Intake;

@TeleOp(name = "GeneralTeleOp")
public class GeneralTeleOp extends OpMode {

    private DcMotor fr;
    private DcMotor fl;
    private DcMotor br;
    private DcMotor bl;

    private Servo FlowerArm;
    private Intake intake; // Commented out for chassis-only testing

    @Override
    public void init() {
        fr = hardwareMap.dcMotor.get("fr");
        fl = hardwareMap.dcMotor.get("fl");
        br = hardwareMap.dcMotor.get("br");
        bl = hardwareMap.dcMotor.get("bl");
        FlowerArm = hardwareMap.servo.get("FlowerArm");

        // Reverse one side (typically the left motors) so forward stick drives straight

        br.setDirection(DcMotor.Direction.REVERSE);
        fr.setDirection(DcMotor.Direction.REVERSE);

        DcMotor intake = new DcMotor(hardwareMap, "intake");

        FlowerArm = new Servo(hardwareMap, "FlowerArm");
    }

    @Override
    public void loop() {

        double y = -gamepad1.left_stick_y;
        double x = gamepad1.left_stick_x;
        double r = gamepad1.right_stick_x;

        boolean a = gamepad1.a;
        if (gamepad1.a) {
            FlowerArm.setPosition(0.8);
        } else if (gamepad1.b) {
            FlowerArm.setPosition(0.2);
        }



        // Mecanum drive
        double flPower = y + x + r;
        double frPower = y - x - r;
        double blPower = y - x + r;
        double brPower = y + x - r;
        // INTake
        double intakePower = y + x - r;

        // Normalise
        double max = Math.max(
                Math.max(Math.abs(flPower), Math.abs(frPower)),
                Math.max(Math.abs(blPower), Math.abs(brPower))
        );

        if (max > 1.0) {
            flPower /= max;
            frPower /= max;
            blPower /= max;
            brPower /= max;
        }

        fl.setPower(flPower);
        fr.setPower(frPower);
        bl.setPower(blPower);
        br.setPower(brPower);
        FlowerArm.setPosition(FlowerArmPosition);



        telemetry.addData("X (Strafe)", x);
        telemetry.addData("Y (Forward)", y);
        telemetry.addData("Rotation", r);

        telemetry.addData("FL", flPower);
        telemetry.addData("FR", frPower);
        telemetry.addData("BL", blPower);
        telemetry.addData("BR", brPower);

        telemetry.update();
    }
}