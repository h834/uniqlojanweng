package androidx.activity;

import android.window.BackEvent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BackEventCompat.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final float f2016a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2017b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2018c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2019d;

    public c(@NotNull BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        a aVar = a.f2015a;
        float d5 = aVar.d(backEvent);
        float e10 = aVar.e(backEvent);
        float b9 = aVar.b(backEvent);
        int c10 = aVar.c(backEvent);
        this.f2016a = d5;
        this.f2017b = e10;
        this.f2018c = b9;
        this.f2019d = c10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackEventCompat{touchX=");
        sb2.append(this.f2016a);
        sb2.append(", touchY=");
        sb2.append(this.f2017b);
        sb2.append(", progress=");
        sb2.append(this.f2018c);
        sb2.append(", swipeEdge=");
        return b.g(sb2, this.f2019d, '}');
    }
}
