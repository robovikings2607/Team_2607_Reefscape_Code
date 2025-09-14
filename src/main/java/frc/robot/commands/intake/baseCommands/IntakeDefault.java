// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.intake.baseCommands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotContainer;
import frc.robot.Constants.ElevatorAndArmMode;
import frc.robot.Constants.IntakeConstants.sensorLocation;
import frc.robot.subsystems.ElevatorSubsystem;
import frc.robot.subsystems.IntakeSubsystem;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class IntakeDefault extends Command {
  /** Creates a new IntakeDefault. */

  RobotContainer m_robot;
  IntakeSubsystem m_intake;
  ElevatorSubsystem m_elevator;

  public IntakeDefault(RobotContainer robot) {
    m_robot = robot;
    m_intake = m_robot.intake;
    m_elevator = m_robot.elevator;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(m_intake);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    if(m_robot.getMode() == ElevatorAndArmMode.ALGAE_HIGH || 
      m_robot.getMode() == ElevatorAndArmMode.ALGAE_LOW){
        m_intake.reverseIntake();
      }
      
    else{
      if(m_elevator.getElevatorPos() > 1.0){
        return;
      }
      
      if(m_intake.hasPiece(sensorLocation.BACK) && m_intake.doesNotHavePiece(sensorLocation.FRONT))
      {
        m_intake.setIntakeSpeed(0.5);
      }

      if(m_intake.hasPiece(sensorLocation.BACK) && m_intake.hasPiece(sensorLocation.FRONT)) {
        m_intake.setIntakeSpeed(0.30);
      }

      if(m_intake.doesNotHavePiece(sensorLocation.BACK))
      {
        m_intake.setIntakeSpeed(0.0);
      }
    }
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
