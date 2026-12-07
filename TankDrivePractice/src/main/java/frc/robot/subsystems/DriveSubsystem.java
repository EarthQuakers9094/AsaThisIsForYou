// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class DriveSubsystem extends SubsystemBase { 
  private final SparkMax rightFrontMotor;
  private final SparkMax rightBackMotor;
  private final SparkMax leftFrontMotor;
  private final SparkMax leftBackMotor;

  private final DifferentialDrive drive;


  public DriveSubsystem() {
    rightFrontMotor = new SparkMax(Constants.DriveConstants.rightFrontMotorID, MotorType.kBrushed);
    rightBackMotor = new SparkMax(Constants.DriveConstants.rightBackMotorID, MotorType.kBrushed);
    leftFrontMotor = new SparkMax(Constants.DriveConstants.leftFrontMotorID, MotorType.kBrushed);
    leftBackMotor = new SparkMax(Constants.DriveConstants.leftBackMotorID, MotorType.kBrushed);

    final SparkMaxConfig rightFrontConfig = new SparkMaxConfig();
    rightFrontConfig.smartCurrentLimit(200).idleMode(IdleMode.kBrake);
    
    rightFrontMotor.configure(rightFrontConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);

    final SparkMaxConfig leftFrontConfig = new SparkMaxConfig();
    leftFrontConfig.smartCurrentLimit(200).idleMode(IdleMode.kBrake);
    leftFrontMotor.configure(leftFrontConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);

    final SparkMaxConfig rightBackConfig = rightFrontConfig;
    rightBackConfig.follow(rightFrontMotor).inverted(true);
    rightBackMotor.configure(rightBackConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);

    final SparkMaxConfig leftBackConfig = rightFrontConfig;
    leftBackConfig.follow(leftFrontMotor).inverted(true);
    leftBackMotor.configure(leftBackConfig, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);

    drive = new DifferentialDrive(leftFrontMotor :: set, rightFrontMotor :: set);
  }

  public void arcadeDrive() {
    drive.Drive(0, 0);
  }



  /**
   * Example command factory method.
   *
   * @return a command
   */
  public Command Drive() {

    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          /* one-time action goes here */
        });
  }

  /**
   * An example method querying a boolean state of the subsystem (for example, a digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */
  public boolean exampleCondition() {
    // Query some boolean state, such as a digital sensor.
    return false;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
