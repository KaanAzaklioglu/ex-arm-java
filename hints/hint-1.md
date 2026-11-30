Read only after you tried for 10 minutes.

# Hint 1: a nudge

Picture the arm sitting still, pointing straight out, level with the floor. Gravity is trying to swing it down.

What is holding it up? If the feedback part of your controller says "no error, output zero", what happens to the arm?

Now tip the arm until it points straight up. Does gravity pull it around as hard as before? So should the push that holds it still be the same number at every angle, or should it change as the arm rises? Which function of the angle goes from its biggest value at level to zero at straight up?

Last check: the encoder and the goal must speak the same unit. Which unit does `ArmFeedforward` expect for the angle?
