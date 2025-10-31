package m5;

import g5.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p5.s;

/* compiled from: ContraintControllers.kt */
/* loaded from: classes.dex */
public final class e extends d<l5.c> {

    /* renamed from: b, reason: collision with root package name */
    public final int f23114b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull n5.f<l5.c> tracker) {
        super(tracker);
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.f23114b = 7;
    }

    @Override // m5.d
    public final int a() {
        return this.f23114b;
    }

    @Override // m5.d
    public final boolean b(@NotNull s workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        if (workSpec.f27077j.f14597a == m.CONNECTED) {
            return true;
        }
        return false;
    }

    @Override // m5.d
    public final boolean c(l5.c cVar) {
        l5.c value = cVar;
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.f22178a && value.f22179b) {
            return false;
        }
        return true;
    }
}
