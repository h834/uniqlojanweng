package o6;

import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: BaseKeyPool.java */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f25591a;

    public c() {
        char[] cArr = h7.k.f15616a;
        this.f25591a = new ArrayDeque(20);
    }

    public abstract l a();

    public abstract zh.f b(sh.f fVar);

    public final l c() {
        l lVar = (l) ((Queue) this.f25591a).poll();
        if (lVar == null) {
            return a();
        }
        return lVar;
    }

    public abstract zh.b d();

    public abstract zh.a e(int i10, zh.a aVar);

    public final void f(l lVar) {
        Object obj = this.f25591a;
        if (((Queue) obj).size() < 20) {
            ((Queue) obj).offer(lVar);
        }
    }
}
