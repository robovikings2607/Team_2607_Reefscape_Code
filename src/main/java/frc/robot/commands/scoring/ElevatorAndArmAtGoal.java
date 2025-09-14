// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.scoring;

import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj.simulation.ElevatorSim;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotContainer;
import frc.robot.subsystems.ArmSubsystem;
import frc.robot.subsystems.ElevatorSubsystem;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class ElevatorAndArmAtGoal extends Command {
  /** Creates a new ElevatorAndArmAtGoal. */
  RobotContainer m_robot;
  ElevatorSubsystem m_elevator;
  ArmSubsystem m_arm;

  public ElevatorAndArmAtGoal(RobotContainer robot) {
    // Use addRequirements() here to declare subsystem dependencies.
    m_robot = robot;
    m_elevator =  m_robot.elevator;
    m_arm = m_robot.arm;
    // addRequirements(m_arm, m_elevator);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {}

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return m_elevator.atGoal() && m_arm.armAtGoal();
  }
}
