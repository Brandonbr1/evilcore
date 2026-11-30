package com.jerios.evilMinecraftFixes.ducks;

import hostileworlds.ai.WorldDirectorMultiDim;

public interface IHW {


    public WorldDirectorMultiDim getWorldDirectorFromDimension(int dim);

    public void tickWorld(int dim);

}
