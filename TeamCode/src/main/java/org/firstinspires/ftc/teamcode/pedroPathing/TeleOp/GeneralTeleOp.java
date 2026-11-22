package org.firstinspires.ftc.teamcode.pedroPathing.TeleOp;

import com.qualcomm.robotcore.hardware.IMU;

import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.pedroPathing.intake.Intake;

@TeleOp(name = "GeneralTeleOp")
public class GeneralTeleOp extends OpMode {

    private DcMotor fr;
    private DcMotor fl;
    private DcMotor br;
    private DcMotor bl;
    // private Intake intake; // Commented out for chassis-only testing

    @Override
    public void init() {
        fr = hardwareMap.dcMotor.get("fr");
        fl = hardwareMap.dcMotor.get("fl");
        br = hardwareMap.dcMotor.get("br");
        bl = hardwareMap.dcMotor.get("bl");

        // Reverse one side (typically the left motors) so forward stick drives straight
        fl.setDirection(DcMotor.Direction.REVERSE);
        bl.setDirection(DcMotor.Direction.REVERSE);

        // intake = new Intake(hardwareMap, "intake");
    }

    @Override
    public void loop() {
        double y = -gamepad1.left_stick_y;
        double x = gamepad1.left_stick_x;
        double r = gamepad1.right_stick_x;

        // Normalize wheel powers so combined values stay within [-1.0, 1.0]
        double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(r), 1);
        double flPower = (y + x + r) / denominator;
        double frPower = (y - x - r) / denominator;
        double blPower = (y - x + r) / denominator;
        double brPower = (y + x - r) / denominator;

        fl.setPower(flPower);
        fr.setPower(frPower);
        bl.setPower(blPower);
        br.setPower(brPower);

        telemetry.addData("fl power", flPower);
        telemetry.addData("fr power", frPower);
        telemetry.addData("bl power", blPower);
        telemetry.addData("br power", brPower);
        telemetry.update();
    }
}