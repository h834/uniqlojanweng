package ws;

import org.jetbrains.annotations.NotNull;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public final class b1 implements j1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f34896a;

    public b1(boolean z10) {
        this.f34896a = z10;
    }

    @Override // ws.j1
    public final a2 b() {
        return null;
    }

    @Override // ws.j1
    public final boolean isActive() {
        return this.f34896a;
    }

    @NotNull
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Empty{");
        if (this.f34896a) {
            str = "Active";
        } else {
            str = "New";
        }
        return androidx.activity.b.h(sb2, str, '}');
    }
}
