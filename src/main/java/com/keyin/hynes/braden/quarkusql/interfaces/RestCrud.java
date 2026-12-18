package com.keyin.hynes.braden.quarkusql.interfaces;
import java.util.List;
import java.util.UUID;
public interface RestCrud<Entity> {
  List<Entity> getAll();
  Entity getOne(final UUID id);
  Entity add(final Entity entity);
  Entity edit(
    final UUID id,
    final Entity changes
  );
  Boolean delete(final UUID id);
}