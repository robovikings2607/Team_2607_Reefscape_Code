// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.scoring;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.RobotContainer;
import frc.robot.Constants.AutoScore;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class AutonCoralScore extends Command {
  /** Creates a new AutonCoralScore. */
  RobotContainer m_robot;
  private boolean m_side, hasScoringPose;
  private Pose2d m_scoringPose, m_robotPose;
  private double scoreX, scoreY, botX, botY;
  private boolean isDone;

  public AutonCoralScore(RobotContainer robot, boolean side) {
    m_robot = robot;
    m_side = side;

    // Use addRequirements() here to declare subsystem dependencies.
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    hasScoringPose = false;
    isDone = false;
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    SmartDashboard.putBoolean("HasScoringPiece", hasScoringPose);
    
    // Check if the robot can lock onto a scoring position.  If it does not,
    // then check if the robot can lock to the scoring position and save it.
    // If there is no scoring position to lock onto, then simply return and wait
    // for the next iteration.
    if(!hasScoringPose){
      m_scoringPose = m_robot.PiCamera.estimateScoringPosition(m_side);
      if(m_scoringPose.equals(Constants.VisionConstants.noPose)) {
        return;
      }
      else {
        hasScoringPose = true;
        scoreX = m_scoringPose.getX();
        scoreY = m_scoringPose.getY();
      }
    }

    // Check if the robot is close to the scoring position, and if it is within
    // a specified distance, then end the command.
    if (hasScoringPose) {
      if (calcDistToScoringPose() < AutoScore.distToShootCoral) {
        isDone = true;
      }
    }

    SmartDashboard.putNumber("DistanceToReef", calcDistToScoringPose());
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return isDone;
  }

  private double calcDistToScoringPose() {
    m_robotPose = m_robot.PiCamera.getRobotPose();

    botX = m_robotPose.getX();
    botY = m_robotPose.getY();

    return Math.sqrt(Math.pow((botX - scoreX),2) + Math.pow((botY - scoreY),2));
  }
}
