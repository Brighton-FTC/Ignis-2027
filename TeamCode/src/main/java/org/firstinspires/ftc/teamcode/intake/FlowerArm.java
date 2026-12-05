package org.firstinspires.ftc.teamcode.intake;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
public class FlowerArm {
    public final Servo servo;

    public FlowerArm(HardwareMap hardwareMap, String name){
        servo = hardwareMap.get(Servo.class, name);
    }

}
