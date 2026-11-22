package org.firstinspires.ftc.teamcode.pedroPathing.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
@Autonomous
public class BluefrontAuto extends OpMode{
   // private DcMotor fr;
    //private DcMotor fl;
    private DcMotor br;
    private DcMotor bl;

    @Override
    public void init(){
      //  fr = hardwareMap.dcMotor.get("fr");
        //fl = hardwareMap.dcMotor.get("fl");
        br = hardwareMap.dcMotor.get("br");
        bl = hardwareMap.dcMotor.get("bl");



    }
    @Override
    public void loop(){
        //fr.setPower(0);
      //  fl.setPower(0);
        br.setPower(0.1);
        bl.setPower(-0.1);
    }

}
