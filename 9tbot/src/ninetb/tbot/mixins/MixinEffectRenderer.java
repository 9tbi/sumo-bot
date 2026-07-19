/*
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.client.particle.EffectRenderer
 *  net.minecraft.client.particle.EntityParticleEmitter
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Overwrite
 *  org.spongepowered.asm.mixin.Shadow
 */
package ninetb.tbot.mixins;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.particle.EntityParticleEmitter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value={EffectRenderer.class})
public abstract class MixinEffectRenderer {
    @Shadow
    private List<EntityParticleEmitter> field_178933_d;

    @Shadow
    protected abstract void func_178922_a(int var1);

    @Overwrite
    public void func_78868_a() {
        try {
            for (int i2 = 0; i2 < 4; ++i2) {
                this.func_178922_a(i2);
            }
            ArrayList list = Lists.newArrayList();
            for (EntityParticleEmitter entityparticleemitter : this.field_178933_d) {
                entityparticleemitter.func_70071_h_();
                if (!entityparticleemitter.field_70128_L) continue;
                list.add(entityparticleemitter);
            }
            this.field_178933_d.removeAll(list);
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
    }
}

