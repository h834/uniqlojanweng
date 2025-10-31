package s0;

import android.graphics.Typeface;
import l0.f;
import m0.e;
import mp.t;

/* compiled from: CallbackWithHandler.java */
/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f30230a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Typeface f30231b;

    public a(t tVar, Typeface typeface) {
        this.f30230a = tVar;
        this.f30231b = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.e eVar = ((e.a) this.f30230a).D0;
        if (eVar != null) {
            eVar.d(this.f30231b);
        }
    }
}
