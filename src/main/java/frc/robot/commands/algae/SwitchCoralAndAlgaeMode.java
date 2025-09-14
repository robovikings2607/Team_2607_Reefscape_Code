// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.algae;

import com.pathplanner.lib.config.RobotConfig;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotContainer;
import frc.robot.Constants.ElevatorAndArmMode;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class SwitchCoralAndAlgaeMode extends Command {
  /** Creates a new SwitchCoralAndAlgaeModew. */
  RobotContainer m_robot;
  ElevatorAndArmMode m_mode;

  public SwitchCoralAndAlgaeMode(RobotContainer robot) {
    // Use addRequirements() here to declare subsystem dependencies.
    m_robot = robot;
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    m_mode = m_robot.getMode();

    switch(m_mode){

      case CORAL:
      m_robot.m_mode = ElevatorAndArmMode.ALGAE_HIGH;
      break;

      case ALGAE_HIGH:
      m_robot.m_mode = ElevatorAndArmMode.ALGAE_LOW;
      break;

      case ALGAE_LOW:
      m_robot.m_mode = ElevatorAndArmMode.CORAL;
      break;

      default:
      m_robot.m_mode = ElevatorAndArmMode.CORAL;
      break;
    }

    System.out.println("Mode is" + m_robot.m_mode);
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
