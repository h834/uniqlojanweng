package d2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import d2.g;
import java.util.ArrayList;

/* compiled from: SystemHandlerWrapper.java */
/* loaded from: classes.dex */
public final class t implements g {

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f11349b = new ArrayList(50);

    /* renamed from: a, reason: collision with root package name */
    public final Handler f11350a;

    /* compiled from: SystemHandlerWrapper.java */
    /* loaded from: classes.dex */
    public static final class a implements g.a {

        /* renamed from: a, reason: collision with root package name */
        public Message f11351a;

        public final void a() {
            Message message = this.f11351a;
            message.getClass();
            message.sendToTarget();
            this.f11351a = null;
            ArrayList arrayList = t.f11349b;
            synchronized (arrayList) {
                if (arrayList.size() < 50) {
                    arrayList.add(this);
                }
            }
        }
    }

    public t(Handler handler) {
        this.f11350a = handler;
    }

    public static a l() {
        a aVar;
        ArrayList arrayList = f11349b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                aVar = new a();
            } else {
                aVar = (a) arrayList.remove(arrayList.size() - 1);
            }
        }
        return aVar;
    }

    @Override // d2.g
    public final boolean a() {
        return this.f11350a.hasMessages(0);
    }

    @Override // d2.g
    public final a b(int i10, int i11, int i12) {
        a l10 = l();
        l10.f11351a = this.f11350a.obtainMessage(i10, i11, i12);
        return l10;
    }

    @Override // d2.g
    public final boolean c(Runnable runnable) {
        return this.f11350a.post(runnable);
    }

    @Override // d2.g
    public final a d(int i10) {
        a l10 = l();
        l10.f11351a = this.f11350a.obtainMessage(i10);
        return l10;
    }

    @Override // d2.g
    public final void e() {
        this.f11350a.removeCallbacksAndMessages(null);
    }

    @Override // d2.g
    public final boolean f(long j10) {
        return this.f11350a.sendEmptyMessageAtTime(2, j10);
    }

    @Override // d2.g
    public final boolean g(int i10) {
        return this.f11350a.sendEmptyMessage(i10);
    }

    @Override // d2.g
    public final boolean h(g.a aVar) {
        a aVar2 = (a) aVar;
        Message message = aVar2.f11351a;
        message.getClass();
        boolean sendMessageAtFrontOfQueue = this.f11350a.sendMessageAtFrontOfQueue(message);
        aVar2.f11351a = null;
        ArrayList arrayList = f11349b;
        synchronized (arrayList) {
            if (arrayList.size() < 50) {
                arrayList.add(aVar2);
            }
        }
        return sendMessageAtFrontOfQueue;
    }

    @Override // d2.g
    public final void i(int i10) {
        this.f11350a.removeMessages(i10);
    }

    @Override // d2.g
    public final a j(int i10, Object obj) {
        a l10 = l();
        l10.f11351a = this.f11350a.obtainMessage(i10, obj);
        return l10;
    }

    @Override // d2.g
    public final Looper k() {
        return this.f11350a.getLooper();
    }
}
