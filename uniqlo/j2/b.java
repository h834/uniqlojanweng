package j2;

import androidx.media3.exoplayer.audio.a;
import d2.y;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17679a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a.C0041a f17680b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Exception f17681c;

    public /* synthetic */ b(a.C0041a c0041a, Exception exc, int i10) {
        this.f17679a = i10;
        this.f17680b = c0041a;
        this.f17681c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f17679a;
        Exception exc = this.f17681c;
        a.C0041a c0041a = this.f17680b;
        switch (i10) {
            case 0:
                c0041a.getClass();
                int i11 = y.f11361a;
                c0041a.f4469b.p(exc);
                return;
            default:
                c0041a.getClass();
                int i12 = y.f11361a;
                c0041a.f4469b.n(exc);
                return;
        }
    }
}
