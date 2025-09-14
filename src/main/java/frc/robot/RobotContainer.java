// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.*;

import java.util.Optional;

import com.ctre.phoenix6.swerve.SwerveModule.DriveRequestType;
import com.ctre.phoenix6.swerve.SwerveRequest;
import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.auto.NamedCommands;

import edu.wpi.first.cameraserver.CameraServer;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.DriverStation.Alliance;
import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
// Imports for local classes
import frc.robot.generated.TunerConstants;
import frc.robot.subsystems.ArmSubsystem;
import frc.robot.subsystems.ClimberSubsystem;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.subsystems.ElevatorSubsystem;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.subsystems.LedSubsystem;
import frc.robot.subsystems.PiCameraSubsystem;
import frc.robot.Constants.AutoScore;
import frc.robot.Constants.ElevatorAndArmMode;
import frc.robot.Constants.OIConstants;
import frc.robot.Constants.ScoringPresets;
import frc.robot.Constants.IntakeConstants.sensorLocation;
// Imports for Commands
import frc.robot.commands.DoNothing;
import frc.robot.commands.algae.SwitchCoralAndAlgaeMode;
import frc.robot.commands.algae.grabAlgaeFromCoralReef;
import frc.robot.commands.algae.pullAlgaeFromReef;
import frc.robot.commands.arm.ShakeArm;
import frc.robot.commands.climber.DeployClimber;
import frc.robot.commands.climber.baseCommands.MoveServos;
import frc.robot.commands.climber.baseCommands.ResetClimber;
import frc.robot.commands.climber.baseCommands.ReverseClimber;
import frc.robot.commands.climber.baseCommands.RunClimber;
import frc.robot.commands.drivetrain.GoToScoringPosition;
import frc.robot.commands.drivetrain.ToggleFieldCentric;
import frc.robot.commands.drivetrain.ToggleHighLowGear;
import frc.robot.commands.elevator.SetElevatorPose;
import frc.robot.commands.intake.baseCommands.AlgaeIntakePickup;
import frc.robot.commands.intake.baseCommands.HasPiece;
import frc.robot.commands.intake.baseCommands.IntakeDefault;
import frc.robot.commands.intake.baseCommands.ReverseIntake;
import frc.robot.commands.intake.baseCommands.RunIntake;
import frc.robot.commands.intake.baseCommands.StopIntake;
import frc.robot.commands.intake.compCommands.FullAutoIntake;
import frc.robot.commands.intake.compCommands.IntakeScoringCommand;
import frc.robot.commands.intake.compCommands.IntakingCommand;
import frc.robot.commands.intake.compCommands.OuttakingCommand;
import frc.robot.commands.intake.compCommands.PartiallyAutoIntake;
import frc.robot.commands.scoring.AutonCoralScore;
import frc.robot.commands.scoring.AutonElevatorAndArmCommand;
import frc.robot.commands.scoring.ElevatorAndArmAtGoal;
import frc.robot.commands.scoring.ElevatorAndArmScorePos;
import frc.robot.commands.scoring.FullScoringSequence;
import frc.robot.commands.scoring.RealScoringCommand;
import frc.robot.commands.scoring.ReturningCommand;
import frc.robot.commands.scoring.ScoringCommand;
import frc.robot.commands.scoring.SetScoringPose;

// Imports for Sub-Systems

public class RobotContainer {

    public Field2d field = new Field2d();

    public ScoringPresets m_preset = ScoringPresets.L4;
    public ElevatorAndArmMode m_mode = ElevatorAndArmMode.CORAL;
    public boolean isStowing = false;

    private double MaxSpeed = TunerConstants.kSpeedAt12Volts.in(MetersPerSecond); // kSpeedAt12Volts desired top speed
    private double MaxAngularRate = RotationsPerSecond.of(0.75).in(RadiansPerSecond); // 3/4 of a rotation per second
                                                                                      // max angular velocity

    /* Setting up bindings for necessary control of the swerve drive platform */
    /* Request for driving in Fieldcentric mode */
    private final SwerveRequest.FieldCentric driveFieldCentric = new SwerveRequest.FieldCentric()
            .withDeadband(MaxSpeed * 0.1).withRotationalDeadband(MaxAngularRate * 0.1) // Add a 10% deadband
            .withDriveRequestType(DriveRequestType.OpenLoopVoltage); // Use open-loop control for drive motors
    /* Request for driving in Robotcentric mode */
    private final SwerveRequest.RobotCentric driveRobotCentric = new SwerveRequest.RobotCentric()
            .withDeadband(MaxSpeed * 0.1).withRotationalDeadband(MaxAngularRate * 0.1) // Add a 10% deadband
            .withDriveRequestType(DriveRequestType.OpenLoopVoltage); // Use open-loop control for drive motors

    private final SwerveRequest.SwerveDriveBrake brake = new SwerveRequest.SwerveDriveBrake();
    private final SwerveRequest.PointWheelsAt point = new SwerveRequest.PointWheelsAt();

    private final Telemetry logger = new Telemetry(MaxSpeed);

    public final CommandSwerveDrivetrain drivetrain = TunerConstants.createDrivetrain();
    // public final PiCameraSubsystem rightCamera = new PiCameraSubsystem(this, "Right_Camera", Constants.VisionConstants.BOT_TO_RIGHT_CAM);
    public final PiCameraSubsystem PiCamera = new PiCameraSubsystem(this);
    public final IntakeSubsystem intake = new IntakeSubsystem(this);
    public final ArmSubsystem arm = new ArmSubsystem(this);
    public final ElevatorSubsystem elevator = new ElevatorSubsystem(this);
    public final ClimberSubsystem climber = new ClimberSubsystem(this); 
    public final LedSubsystem LEDright = new LedSubsystem(this);
//    public final LedSubsystem LEDleft = new LedSubsystem(this, 1,92);
    // Create the Xbox controllers for the operator and the driver
    public OI driverController = new OI(OIConstants.kDriverControllerPort);
    // public operatorController = new OI(OIConstants.kOperatorControllerPort);

    SendableChooser<Command> autoChooser;

    private boolean fieldCentricDrive = true;
    private boolean lowGear = true;
    private double highGear = 1.0; // 0.6 or 60% (max speed) for competition
    private double slowGear = 0.3; // 0.2 or 20% of max speed for competition
    private double driveSpeedScale = (lowGear ? slowGear : highGear);

    public boolean safeToMove = false;

    // public CameraServer cameraServer;
    

    // This field holds the scoring position for the elevator and arm.
    // The default is Level 4 coral.  This can be changed by the driver.

    public RobotContainer() {

        configureBindings();

        // List the PathPlanner Named commands here, before the autoChooser is built.
        // Example:
        // NamedCommands.registerCommand("IntakeAndIndex", new IntakeAndIndex(this));
        NamedCommands.registerCommand("DoNothing", new DoNothing());
        NamedCommands.registerCommand("ScoringCommand", new ElevatorAndArmScorePos(this, ScoringPresets.L4, true));
        NamedCommands.registerCommand("ScoringCommandL1", new ElevatorAndArmScorePos(this, ScoringPresets.L1, true));
        NamedCommands.registerCommand("ReturningCommand", new ReturningCommand(this, ScoringPresets.STOW));
        NamedCommands.registerCommand("HasPiece", new HasPiece(this, sensorLocation.BACK));
        NamedCommands.registerCommand("FullyIntakePiece", new FullAutoIntake(this));
        NamedCommands.registerCommand("PartiallyIntakePiece", new PartiallyAutoIntake(this));
        NamedCommands.registerCommand("ElevatorAndArmAtGoal", new ElevatorAndArmAtGoal(this));
        NamedCommands.registerCommand("ScorePiece", new IntakeScoringCommand(this));
        NamedCommands.registerCommand("ShakeArm", new ShakeArm(this));
        NamedCommands.registerCommand("autonCoralLeft", new AutonCoralScore(this, AutoScore.LEFT));
        NamedCommands.registerCommand("autonCoralRight", new AutonCoralScore(this, AutoScore.RIGHT));
        // Build an auto chooser. This will use Commands.none() as the default option.
        // As an example, this will only show autos that start with "comp" while at
        // competition as defined by the programmer
        autoChooser = AutoBuilder.buildAutoChooser();
        SmartDashboard.putData("Auto Chooser", autoChooser);
        
        SmartDashboard.putData("Field!!!", field);

        // SmartDashboard.putData?("Elevator&ArmPreset", preset)

        setFieldCentric(true);

        // Set subsystems default commmands
        intake.setDefaultCommand(new IntakeDefault(this));

        // cameraServer.startAutomaticCapture();
    }

    private void configureBindings() {

        SmartDashboard.putBoolean("FieldCentricMode", fieldCentricDrive);
        SmartDashboard.putBoolean("HighGear", !lowGear);

        // Initialize the swerve drive to be controlled by the driver's controller
        setDrivetrainMode();

        // reset the field-centric heading on left bumper press
        driverController.startButton.onTrue(drivetrain.runOnce(() -> drivetrain.seedFieldCentric()));

        // toggle between field-centric and robot-centric drive
        // driverController.buttonY.onTrue(new ToggleFieldCentric(this));

        //driverController.leftBumper.onTrue(new GoToScoringPosition(this, false)); //left branch
        //driverController.rightBumper.onTrue(new GoToScoringPosition(this, true)); //right branch

        // toggle between hi gear and low gear
        driverController.rightStick.onTrue(new ToggleHighLowGear(this));

        //Climber
        driverController.rightBumper.onTrue(new FullScoringSequence(this, AutoScore.RIGHT));
        driverController.leftBumper.onTrue(new FullScoringSequence(this, AutoScore.LEFT));

        //Elevator & Arm
        driverController.buttonY.onTrue(new SetScoringPose(this, ScoringPresets.L4));
        driverController.buttonB.onTrue(new SetScoringPose(this, ScoringPresets.L3));
        driverController.buttonX.onTrue(new SetScoringPose(this, ScoringPresets.L2));
        driverController.buttonA.onTrue(new ReturningCommand(this, ScoringPresets.STOW));

        driverController.povEast.whileTrue(new RealScoringCommand(this));
        driverController.leftTriggerButton.onTrue(new SwitchCoralAndAlgaeMode(this));

        //Intake4
        driverController.rightTriggerButton.whileTrue(new IntakeScoringCommand(this));
        driverController.povWest.whileTrue(new ReverseIntake(this));

        //Climber
        driverController.povSouth.whileTrue(new SetScoringPose(this, ScoringPresets.L1));
        driverController.povNorth.whileTrue(new RunClimber(this));        
        driverController.backButton.onTrue(new DeployClimber(this));
        //  driverController.leftStick.onTrue(new ResetClimber(this));

        // driverController.startButton.onTrue(new ShakeArm(this));

        drivetrain.registerTelemetry(logger::telemeterize);
    }

    // Toggle low gear and high gear speeds
    public void toggleHiLoGear() {
        lowGear = !lowGear;
        driveSpeedScale = (lowGear ? slowGear : highGear);
        SmartDashboard.putBoolean("HighGear", !lowGear);
    }

    public boolean isLowGear(){
        return lowGear;
    }

    // Set the swerve mode drive to field centric (true) or robot centric (false)
    public void setFieldCentric(boolean state) {
        fieldCentricDrive = state;
        SmartDashboard.putBoolean("FieldCentricMode", fieldCentricDrive);
        setDrivetrainMode();
    }

    // Return the swerve drive mode. True for field centric and false for robot
    // centric.
    public boolean getFieldCentric() {
        return fieldCentricDrive;
    }

    public ElevatorAndArmMode getMode(){
        return m_mode;
    }

    // Toggle the swerve drive mode between field centric and robot centric
    // If it is field centric, change it to robot centric
    // If it is robot centric, change it to field centric
    public void toggleDriveMode() {
        setFieldCentric(!fieldCentricDrive);
        SmartDashboard.putBoolean("FieldCentricMode", fieldCentricDrive);
        // setDrivetrainMode();
    }

    public void setScoringPreset(ScoringPresets preset){
        m_preset = preset;
    }

    public ScoringPresets getScoringPreset(){
        return m_preset;
    }

    // This method is called to modify the drivetrain mode
    private void setDrivetrainMode() {
        if (getFieldCentric()) {
            drivetrain.setDefaultCommand( // Drivetrain will execute this command periodically
            drivetrain.applyRequest(() -> driveFieldCentric
                .withVelocityX(-driverController.controller.getLeftY() * MaxSpeed * driveSpeedScale) // Drive forward with negative Y (forward)
                .withVelocityY(-driverController.controller.getLeftX() * MaxSpeed * driveSpeedScale) // Drive left with negative X (left)
                .withRotationalRate(-driverController.controller.getRightX() * MaxAngularRate * driveSpeedScale) // Drive counterclockwise with negative X (left)
            ));
        } else {
            drivetrain.setDefaultCommand( // Drivetrain will execute this command periodically
                    drivetrain.applyRequest(() -> driveRobotCentric
                    .withVelocityX(-driverController.controller.getLeftY() * MaxSpeed * driveSpeedScale) // Drive forward with negative Y (forward)
                    .withVelocityY(-driverController.controller.getLeftX() * MaxSpeed * driveSpeedScale) // Drive left with negative X (left)
                    .withRotationalRate(-driverController.controller.getRightX() * MaxAngularRate * driveSpeedScale) // Drive counterclockwise with negative X (left)
                    ));
        }
    }

    // Returns 0 if reading the alliance color fails
    // Returns 1 if the alliance is Red
    // Returns -1 if the alliance is Blue
    public int readAllianceSign() {
        int allianceSign = 0;

        Optional<Alliance> myAlliance = DriverStation.getAlliance(); // Get alliance information

        if (myAlliance.isPresent()) {
            if (myAlliance.get() == Alliance.Red) {
                allianceSign = 1;
            }
            if (myAlliance.get() == Alliance.Blue) {
                allianceSign = -1;
            }
        }

        if ((allianceSign == 0) && !RobotBase.isReal()) {
            allianceSign = Constants.Simulation.simAlliance;
        }

        SmartDashboard.putNumber("AllianceSign", allianceSign);

        return allianceSign;
    }

    public Command getAutonomousCommand() {
        return autoChooser.getSelected();
    }
}
