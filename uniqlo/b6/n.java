package b6;

import java.util.Arrays;
import java.util.List;

/* compiled from: ShapeGroup.java */
/* loaded from: classes.dex */
public final class n implements b {

    /* renamed from: a, reason: collision with root package name */
    public final String f6639a;

    /* renamed from: b, reason: collision with root package name */
    public final List<b> f6640b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6641c;

    public n(String str, List<b> list, boolean z10) {
        this.f6639a = str;
        this.f6640b = list;
        this.f6641c = z10;
    }

    @Override // b6.b
    public final w5.b a(u5.i iVar, c6.b bVar) {
        return new w5.c(iVar, bVar, this);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f6639a + "' Shapes: " + Arrays.toString(this.f6640b.toArray()) + '}';
    }
}
