package h1;

import android.view.Choreographer;

/* compiled from: ViewDataBinding.java */
/* loaded from: classes.dex */
public final class w implements Choreographer.FrameCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f15099a;

    public w(v vVar) {
        this.f15099a = vVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        this.f15099a.f15079b.run();
    }
}
