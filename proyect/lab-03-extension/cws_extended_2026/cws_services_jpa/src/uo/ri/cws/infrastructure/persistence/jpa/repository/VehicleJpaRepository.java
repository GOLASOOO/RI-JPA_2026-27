package uo.ri.cws.infrastructure.persistence.jpa.repository;

import java.util.Optional;

import uo.ri.cws.application.repository.VehicleRepository;
import uo.ri.cws.domain.Vehicle;
import uo.ri.cws.domain.types.LicensePlate;

public class VehicleJpaRepository implements VehicleRepository {

	@Override
	public void add(Vehicle t) {
		// TODO Auto-generated method stub

	}

	@Override
	public void remove(Vehicle t) {
		// TODO Auto-generated method stub

	}

	@Override
	public Optional<Vehicle> findById(String id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public Optional<Vehicle> findByPlate(LicensePlate plate) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

}
