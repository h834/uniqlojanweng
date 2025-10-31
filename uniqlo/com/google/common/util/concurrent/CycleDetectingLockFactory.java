package com.google.common.util.concurrent;

import aj.t;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import wd.h;
import xd.c0;
import xd.d0;
import xd.e0;
import xd.x;

/* loaded from: classes2.dex */
public final class CycleDetectingLockFactory {

    /* loaded from: classes2.dex */
    public static final class PotentialDeadlockException extends b {
        @Override // java.lang.Throwable
        public final String getMessage() {
            String message = super.getMessage();
            Objects.requireNonNull(message);
            return new StringBuilder(message).toString();
        }
    }

    /* loaded from: classes2.dex */
    public class a extends ThreadLocal<ArrayList<c>> {
        @Override // java.lang.ThreadLocal
        public final ArrayList<c> initialValue() {
            c0.b(3, "initialArraySize");
            return new ArrayList<>(3);
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends IllegalStateException {
        static {
            x.v(CycleDetectingLockFactory.class.getName(), b.class.getName(), c.class.getName());
        }
    }

    /* loaded from: classes2.dex */
    public static class c {
    }

    static {
        boolean z10;
        d0 d0Var = new d0();
        e0.n nVar = e0.n.WEAK;
        e0.n nVar2 = d0Var.f35375b;
        if (nVar2 == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        t.B(nVar2, "Key strength was already set to %s", z10);
        nVar.getClass();
        d0Var.f35375b = nVar;
        e0.n nVar3 = e0.n.STRONG;
        if (nVar != nVar3) {
            d0Var.f35374a = true;
        }
        if (!d0Var.f35374a) {
            new ConcurrentHashMap(16, 0.75f, 4);
        } else {
            e0.a aVar = e0.f35376r;
            if (d0Var.a() == nVar3 && ((e0.n) h.a(null, nVar3)) == nVar3) {
                new e0(d0Var, e0.o.a.f35411a);
            } else if (d0Var.a() == nVar3 && ((e0.n) h.a(null, nVar3)) == nVar) {
                new e0(d0Var, e0.q.a.f35414a);
            } else if (d0Var.a() == nVar && ((e0.n) h.a(null, nVar3)) == nVar3) {
                new e0(d0Var, e0.u.a.f35419a);
            } else if (d0Var.a() == nVar && ((e0.n) h.a(null, nVar3)) == nVar) {
                new e0(d0Var, e0.w.a.f35423a);
            } else {
                throw new AssertionError();
            }
        }
        Logger.getLogger(CycleDetectingLockFactory.class.getName());
        new a();
    }
}
