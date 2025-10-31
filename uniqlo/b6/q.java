package b6;

import ag.x;
import w5.r;

/* compiled from: ShapeTrimPath.java */
/* loaded from: classes.dex */
public final class q implements b {

    /* renamed from: a, reason: collision with root package name */
    public final a f6657a;

    /* renamed from: b, reason: collision with root package name */
    public final a6.b f6658b;

    /* renamed from: c, reason: collision with root package name */
    public final a6.b f6659c;

    /* renamed from: d, reason: collision with root package name */
    public final a6.b f6660d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f6661e;

    /* compiled from: ShapeTrimPath.java */
    /* loaded from: classes.dex */
    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static a forId(int i10) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return INDIVIDUALLY;
                }
                throw new IllegalArgumentException(x.f("Unknown trim path type ", i10));
            }
            return SIMULTANEOUSLY;
        }
    }

    public q(String str, a aVar, a6.b bVar, a6.b bVar2, a6.b bVar3, boolean z10) {
        this.f6657a = aVar;
        this.f6658b = bVar;
        this.f6659c = bVar2;
        this.f6660d = bVar3;
        this.f6661e = z10;
    }

    @Override // b6.b
    public final w5.b a(u5.i iVar, c6.b bVar) {
        return new r(bVar, this);
    }

    public final String toString() {
        return "Trim Path: {start: " + this.f6658b + ", end: " + this.f6659c + ", offset: " + this.f6660d + "}";
    }
}
