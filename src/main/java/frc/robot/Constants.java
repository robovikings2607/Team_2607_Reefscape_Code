/*----------------------------------------------------------------------------*/
/* Copyright (c) 2019 FIRST. All Rights Reserved.                             */
/* Open Source Software - may be modified and shared by FRC teams. The code   */
/* must be accompanied by the FIRST BSD license file in the root directory of */
/* the project.                                                               */
/*----------------------------------------------------------------------------*/

package frc.robot;

import org.photonvision.targeting.PhotonPipelineResult;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.geometry.Translation3d;
import edu.wpi.first.math.trajectory.TrapezoidProfile;
import edu.wpi.first.math.trajectory.TrapezoidProfile.Constraints;
import edu.wpi.first.math.util.Units;

public final class Constants {
  
 public static final class ArmConstants {
    // public static final double ARM_REDUCTION = 5.0 * 5.0* 3.0 * (66.0/24.0);
    public static final int ARM_MOTOR_ID = 15;

    public static final double ARM_ZERO = 0.453;  // Old one before rebuild was 0.458.  This needs to be readjusted. 
    public static final double ARM_LOW_ALGAE_POSE = (ARM_ZERO - 0.121);
    public static final double ARM_HIGH_ALGAE_POSE = (ARM_ZERO - 0.121);
    public static final double ARM_SCORE_POSE = (ARM_ZERO - 0.0454); 
    public static final double ARM_STOW_POSE = (ARM_ZERO - 0.0006); // Minus 0.014 original
    public static final double ARM_L1_POSE = (ARM_ZERO - 0.017);


    public static final double ARM_THRESHOLD = ARM_SCORE_POSE + 0.005; // prolly need to change, using the zero might be better


    public static double ARM_P = 4.75;
    public static double ARM_I = 0.0;
    public static double ARM_D = 0.05;

    public static final boolean EnableTuning = true;

    public static enum ArmPresets {
      STOW,
      SCORE
    }
  }
  
  public static final class IntakeConstants{
    public static final int INTAKE_MOTOR_ID = 30; /// CANID of the SparkMAX controller for the intake motor.
    public static final int INTAKE_BACK_SENSOR_ID = 24;
    public static final int INTAKE_FRONT_SENSOR_ID = 25;
    public static final double INTAKE_SPEED = 0.50; //Speed of the intake motor (0.0 - 1.0)
    public static final boolean INTAKE_INVERTED = false;
    // public static final double TRIGGER_DISTANCE = .4; //Stop if laser sensor detects a game piece within 10 milimeters
    public static double IntakeSensorTriggerDistanceMm = 60;
    public static enum sensorLocation {
      FRONT,
      BACK
    }

  }

  public static final class ElevatorConstants{
    public static final int RIGHT_ELEVATOR_MOTOR_ID = 13;
    public static final int LEFT_ELEVATOR_MOTOR_ID = 14;
    public static final double ELEVATOR_SPEED = 1.0;

    public static final double kS = 0.12;


    public static final double ELEVATOR_STOW_POSITION = 0.0;
    public static final double ELEVATOR_ZERO = 0.0;
    public static final double ELEVATOR_ALGAE_LOW_POSITION = 18.0;
    public static final double ELEVATOR_ALGAE_HIGH_POSITION = 30.0;
    public static final double ELEVATOR_L1_POSITION = 0.75; //.25
    public static final double ELEVATOR_L2_POSITION = 11.0;
    public static final double ELEVATOR_L3_POSITION = 24.0;
    public static final double ELEVATOR_L4_POSITION = 43.5; //43.5

    public static final double ELEVATOR_ARM_MOVE_LIMIT = 1.0; // Above this level, the arm must be out.

    //Elevator Presets
    public static enum ElevatorPresets{
      STOW,
      ZERO,
      ALGAE,
      L1,
      L2,
      L3,
      L4
    }
  }

  public static enum ScoringPresets{
    STOW,
    ALGAE_LOW,
    ALGAE_HIGH,
    L1,
    L2,
    L3,
    L4
  }

  public static enum ElevatorAndArmMode{
    CORAL,
    ALGAE_LOW,
    ALGAE_HIGH
  }

  public static final class ClimberConstants{
    public static final int CLIMBER_MOTOR_ID = 20; ///CANID of the SparkMax controller for the climber motor
    public static final double CLIMBER_SPEED = -1.0;
    public static final boolean CLIMBER_INVERTED = false;

  }

  public static final class VisionConstants {
    // For the robot to camera transforms, the robot coordinates are used.
    // The input to the transform is the distance, in meters, from the center
    // of the robot to the location where the camera is mounted.  Check the FRC
    // site for additional information on the robot coordinate system.
    // Looking at the robot from above with the front on top:
    // X is positive towards the front of the robot and negative towards the rear
    // Y is positive towards the left and negative towards the right
    // Z is positive away from the ground and negative towards the ground
    // For the rotations, the angle is in radians as follows:
    // Roll is rotation around the X axis (not used) 
    // Pitch is rotation around the Y axis (not used)
    // Yaw is rotation around the Z axis and it is positive counter clockwise and
    // negative clockwise
    public static final Transform3d BOT_TO_LEFT_CAM = new Transform3d(
     new Translation3d(
        Units.inchesToMeters(7.0), //Forward/back
        Units.inchesToMeters(12.5), //Left/Right
        Units.inchesToMeters(11.5)),//Up/down
      new Rotation3d(Math.toRadians(0), Math.toRadians(5.0), Math.toRadians(1.0))
      ); 

    public static final Transform3d BOT_TO_RIGHT_CAM = new Transform3d(
      new Translation3d(
        Units.inchesToMeters(7.0), //Forward/back
        Units.inchesToMeters(-11.5), //Left/Right
        Units.inchesToMeters(11.5)), //Up/Down
      new Rotation3d(Math.toRadians(0), 0, Math.toRadians(0))
    );

    public static final double AMBIGUITY_THRESHOLD = 0.3;
    public static final double minAprilTagSize = 0.8; // This is the minimum size for an AprilTag to be considered good to work with.
    public static final double midRangeAprilTagSize = 0.4;
    public static final double minAprilTagAngleToRobot = Math.PI/4;  // This is the minimum angle delta bewteen robot and AprilTag for an AprilTag to be considered good to work with.

    public static final Pose2d noPose = new Pose2d();
    public static final PhotonPipelineResult noPipeResult = new PhotonPipelineResult();
  }

  public static final class OIConstants {
    public static final int kDriverControllerPort = 1;
    public static final int kOperatorControllerPort = 0;

  }

  public static final class AutoScore{
    // Constants to select which coral branch to score, the left or the right, from the perspective of the driver.
    public static final boolean RIGHT  = true;  // Scoring position is to the right of the driver's perspective.
    public static final boolean LEFT = false;   // Scoring position is to the left of the driver's perspective.

    // Distance from scoring position (referenced to the center of the robot) to the AprilTag.  This distance is
    // measured along a line perpendicular to the AprilTag.
    public static final double scorePosDistance = 0.47;  // Units are meters. This distance should be adjected depending on robot length.
    public static final double algaePosDistance = 0.47;  // Units are meters.  This is the distance from the coral reef to the center of the robot.
    public static final double scoreL1Distance = 0.40;   // Units are meters.  

    // Distance from the center of the AprilTag to scoring position to either the left or right or the AprilTag.
    // The scoring positions are symetric to the left or right (i.e., same distance to the right or left or the
    // AprilTag)
    public static final double scorePosOffset_LEFT = 0.165; // In meters.  Scoring position distance to the LEFT of the AprilTag for LEFT branch scoring.
    public static final double scorePosOffset_RIGHT = 0.165; // In meters.  Scoring position distance to the RIGHT of the AprilTag for RIGHT branch scoring.

    public static final double scoreL1Offset_LEFT = 0.5158; // In meters.  Scoring position distance to the LEFT of the AprilTag for LEFT branch scoring.
    public static final double scoreL1Offset_RIGHT = 0.5158; // In meters.  Scoring position distance to the RIGHT of the AprilTag for RIGHT branch scoring.

    public static final double scoreL1Oangle_LEFT = 0; // In degrees.  This is the end robot angle with respect to the reef.  NOTE: adjusting this angle may require adjusting the distance.
    public static final double scoreL1Oangle_RIGHT = 0; // In degrees.  This is the end robot angle with respect to the reef. NOTE: adjusting this angle may require adjusting the distance.

    // Maximum time allowed for executing the GoToScoringPosition command
    public static final double maxTime = 2.0;  // Time out in seconds.
    public static final double distToShootCoral = 0.2; // This is the distance from the scoring position to shoot the coral for auton.
  }

  public static final class LogConstants {
    public static final String logFolderName = "/home/lvuser/pathlogs/";
    public static final String logFileName = "pathLog.csv";
  }

  public static final class Simulation {
    public static final Pose2d LEFT_BOTTOM_CORNER = new Pose2d(new Translation2d(-8.2423, -4.0513), new Rotation2d());  // 2023 game LEFT_BOTTOM_CORNER was at -8.2423, -4.0513
    public static final int simAlliance = 1; // 1 for Red Alliance and -1 for Blue Alliance
  }
  
}