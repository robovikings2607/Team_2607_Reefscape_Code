// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.intake.baseCommands;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotContainer;
import frc.robot.subsystems.IntakeSubsystem;

public class ReverseIntake extends Command {

  private IntakeSubsystem m_Intake;
  private Timer timer = new Timer();

  /** Creates a new bringPieceIn. */
  public ReverseIntake(RobotContainer robot) {
    m_Intake = robot.intake;
    addRequirements(m_Intake);
    
    // Use addRequirements() here to declare subsystem dependencies.
  }
 ;
  // Called when the command is initially scheduled.
  @Override
  public void initialize() {

   m_Intake.reverseIntake();

   timer.reset();
   timer.start();
    
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {}

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    m_Intake.stopIntake();
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return timer.get() > 0.2;
  }
}