// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.arm;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotContainer;
import frc.robot.Constants.ArmConstants;
import frc.robot.Constants.ArmConstants.ArmPresets;
import frc.robot.Constants.ScoringPresets;
import frc.robot.subsystems.ArmSubsystem;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class SetArmPose extends Command {
  /** Creates a new ArmToStow. */
  ArmSubsystem m_Arm;
  RobotContainer m_robot;
  ScoringPresets set;
  double ArmGoal;

  public SetArmPose(RobotContainer robot, ScoringPresets preset) {
    // Use addRequirements() here to declare subsystem dependencies.
    m_robot = robot;
    m_Arm = m_robot.arm;
    set = preset;
    addRequirements(m_Arm);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {

    switch (set){

      case STOW:
        ArmGoal = ArmConstants.ARM_STOW_POSE;
        break;

      case L1:
        ArmGoal = ArmConstants.ARM_STOW_POSE;
        break;      
    
      case L2:
        ArmGoal = ArmConstants.ARM_SCORE_POSE;
        break;

      case L3:
        ArmGoal = ArmConstants.ARM_SCORE_POSE;
        break;

      case L4:
        ArmGoal = ArmConstants.ARM_SCORE_POSE;
        break;

      default:
        ArmGoal = ArmConstants.ARM_STOW_POSE;
        break;
    }

    m_Arm.setGoal(ArmGoal);
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {}

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return true;
  }
}