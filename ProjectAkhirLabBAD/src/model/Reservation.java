package model;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;

public class Reservation {
	private String reservationID;
	private String userID;
	private LocalDate reservationDate;
	private LocalTime startReservationTime;
	private LocalTime endReservationTime;
	private String reservationStatus;
	public Reservation(String reservationID, String userID, LocalDate reservationDate, LocalTime startReservationTime,
			LocalTime endReservationTime, String reservationStatus) {
		super();
		this.reservationID = reservationID;
		this.userID = userID;
		this.reservationDate = reservationDate;
		this.startReservationTime = startReservationTime;
		this.endReservationTime = endReservationTime;
		this.reservationStatus = reservationStatus;
	}
	public String getReservationID() {
		return reservationID;
	}
	public void setReservationID(String reservationID) {
		this.reservationID = reservationID;
	}
	public String getUserID() {
		return userID;
	}
	public void setUserID(String userID) {
		this.userID = userID;
	}
	public LocalDate getReservationDate() {
		return reservationDate;
	}
	public void setReservationDate(LocalDate reservationDate) {
		this.reservationDate = reservationDate;
	}
	public LocalTime getStartReservationTime() {
		return startReservationTime;
	}
	public void setStartReservationTime(LocalTime startReservationTime) {
		this.startReservationTime = startReservationTime;
	}
	public LocalTime getEndReservationTime() {
		return endReservationTime;
	}
	public void setEndReservationTime(LocalTime endReservationTime) {
		this.endReservationTime = endReservationTime;
	}
	public String getReservationStatus() {
		return reservationStatus;
	}
	public void setReservationStatus(String reservationStatus) {
		this.reservationStatus = reservationStatus;
	}
	
	
	
}
