package org.firstinspires.ftc.teamcode.pedroPathing.intake;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
public class Intake {
    public final DcMotorEx motor;

    public Intake(HardwareMap hardwareMap, String name){
        motor = hardwareMap.get(DcMotorEx.class, name);
    }

    public void startIntake(){
        motor.setPower(0.8);
    }

    public void startIntakeReverse(){
        motor.setPower(-0.8);
    }

    public void stopIntake(){
        motor.setPower(0.0);
    }

}
