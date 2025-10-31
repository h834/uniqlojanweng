package bd;

import android.graphics.Typeface;

/* compiled from: CancelableFontCallback.java */
/* loaded from: classes2.dex */
public final class a extends androidx.datastore.preferences.protobuf.f {

    /* renamed from: b, reason: collision with root package name */
    public final Typeface f6704b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0074a f6705c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6706d;

    /* compiled from: CancelableFontCallback.java */
    /* renamed from: bd.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0074a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0074a interfaceC0074a, Typeface typeface) {
        this.f6704b = typeface;
        this.f6705c = interfaceC0074a;
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final void k(int i10) {
        if (!this.f6706d) {
            this.f6705c.a(this.f6704b);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final void o(Typeface typeface, boolean z10) {
        if (!this.f6706d) {
            this.f6705c.a(typeface);
        }
    }
}
