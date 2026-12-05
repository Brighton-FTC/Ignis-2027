package org.firstinspires.ftc.teamcode.pedroPathing.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
@TeleOp(name = "MotorTest")
public class MotorTest extends OpMode {
    private DcMotor fr, fl, br, bl;

    @Override
    public void init() {
        fr = hardwareMap.dcMotor.get("fr");
        fl = hardwareMap.dcMotor.get("fl");
        br = hardwareMap.dcMotor.get("br");
        bl = hardwareMap.dcMotor.get("bl");
        bl.setDirection(DcMotor.Direction.REVERSE);
        fl.setDirection(DcMotor.Direction.REVERSE);
    }

    @Override
    public void loop() {
        fl.setPower(gamepad1.x ? 0.3 : 0);
        fr.setPower(gamepad1.b ? 0.3 : 0);
        bl.setPower(gamepad1.a ? 0.3 : 0);
        br.setPower(gamepad1.y ? 0.3 : 0);
        telemetry.addLine("X=FL  B=FR  A=BL  Y=BR");
        telemetry.update();
    }
}