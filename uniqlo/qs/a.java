package qs;

import java.util.Random;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformRandom.kt */
/* loaded from: classes2.dex */
public abstract class a extends c {
    @Override // qs.c
    public final int a(int i10) {
        return ((-i10) >> 31) & (e().nextInt() >>> (32 - i10));
    }

    @Override // qs.c
    public final int b() {
        return e().nextInt();
    }

    @Override // qs.c
    public final int d() {
        return e().nextInt(2147418112);
    }

    @NotNull
    public abstract Random e();
}
