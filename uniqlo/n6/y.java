package n6;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* compiled from: ResourceRecycler.java */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public boolean f24276a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f24277b = new Handler(Looper.getMainLooper(), new a());

    /* compiled from: ResourceRecycler.java */
    /* loaded from: classes.dex */
    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what == 1) {
                ((v) message.obj).b();
                return true;
            }
            return false;
        }
    }

    public final synchronized void a(v<?> vVar, boolean z10) {
        if (!this.f24276a && !z10) {
            this.f24276a = true;
            vVar.b();
            this.f24276a = false;
        }
        this.f24277b.obtainMessage(1, vVar).sendToTarget();
    }
}
