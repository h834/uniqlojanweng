package p6;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: DiskCacheWriteLocker.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f27113a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final C0361b f27114b = new C0361b();

    /* compiled from: DiskCacheWriteLocker.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final ReentrantLock f27115a = new ReentrantLock();

        /* renamed from: b, reason: collision with root package name */
        public int f27116b;
    }

    /* compiled from: DiskCacheWriteLocker.java */
    /* renamed from: p6.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0361b {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayDeque f27117a = new ArrayDeque();
    }

    public final void a(String str) {
        a aVar;
        synchronized (this) {
            Object obj = this.f27113a.get(str);
            h7.j.b(obj);
            aVar = (a) obj;
            int i10 = aVar.f27116b;
            if (i10 >= 1) {
                int i11 = i10 - 1;
                aVar.f27116b = i11;
                if (i11 == 0) {
                    a aVar2 = (a) this.f27113a.remove(str);
                    if (aVar2.equals(aVar)) {
                        C0361b c0361b = this.f27114b;
                        synchronized (c0361b.f27117a) {
                            if (c0361b.f27117a.size() < 10) {
                                c0361b.f27117a.offer(aVar2);
                            }
                        }
                    } else {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", safeKey: " + str);
                    }
                }
            } else {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f27116b);
            }
        }
        aVar.f27115a.unlock();
    }
}
