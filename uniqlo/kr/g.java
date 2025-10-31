package kr;

import java.util.concurrent.ThreadFactory;
import wq.o;

/* compiled from: NewThreadScheduler.java */
/* loaded from: classes2.dex */
public final class g extends wq.o {

    /* renamed from: d, reason: collision with root package name */
    public static final i f21949d = new i("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())), false);

    /* renamed from: c, reason: collision with root package name */
    public final ThreadFactory f21950c = f21949d;

    @Override // wq.o
    public final o.c a() {
        return new h(this.f21950c);
    }
}
