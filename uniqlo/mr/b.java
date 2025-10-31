package mr;

import a0.f;
import aj.t;
import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import qt.c;

/* compiled from: SubscriptionHelper.java */
/* loaded from: classes2.dex */
public enum b implements c {
    CANCELLED;

    public static void deferredRequest(AtomicReference<c> atomicReference, AtomicLong atomicLong, long j10) {
        c cVar = atomicReference.get();
        if (cVar != null) {
            cVar.request(j10);
            return;
        }
        if (validate(j10)) {
            t.g(atomicLong, j10);
            c cVar2 = atomicReference.get();
            if (cVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    cVar2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<c> atomicReference, AtomicLong atomicLong, c cVar) {
        if (setOnce(atomicReference, cVar)) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                cVar.request(andSet);
                return true;
            }
            return true;
        }
        return false;
    }

    public static boolean replace(AtomicReference<c> atomicReference, c cVar) {
        boolean z10;
        do {
            c cVar2 = atomicReference.get();
            z10 = false;
            if (cVar2 == CANCELLED) {
                if (cVar != null) {
                    cVar.cancel();
                }
                return false;
            }
            while (true) {
                if (atomicReference.compareAndSet(cVar2, cVar)) {
                    z10 = true;
                    break;
                }
                if (atomicReference.get() != cVar2) {
                    break;
                }
            }
        } while (!z10);
        return true;
    }

    public static void reportMoreProduced(long j10) {
        rr.a.a(new ProtocolViolationException(f.g("More produced than requested: ", j10)));
    }

    public static void reportSubscriptionSet() {
        rr.a.a(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<c> atomicReference, c cVar) {
        c cVar2;
        boolean z10;
        do {
            cVar2 = atomicReference.get();
            z10 = false;
            if (cVar2 == CANCELLED) {
                if (cVar != null) {
                    cVar.cancel();
                }
                return false;
            }
            while (true) {
                if (atomicReference.compareAndSet(cVar2, cVar)) {
                    z10 = true;
                    break;
                }
                if (atomicReference.get() != cVar2) {
                    break;
                }
            }
        } while (!z10);
        if (cVar2 != null) {
            cVar2.cancel();
        }
        return true;
    }

    public static boolean setOnce(AtomicReference<c> atomicReference, c cVar) {
        boolean z10;
        Objects.requireNonNull(cVar, "s is null");
        while (true) {
            if (atomicReference.compareAndSet(null, cVar)) {
                z10 = true;
                break;
            }
            if (atomicReference.get() != null) {
                z10 = false;
                break;
            }
        }
        if (z10) {
            return true;
        }
        cVar.cancel();
        if (atomicReference.get() != CANCELLED) {
            reportSubscriptionSet();
        }
        return false;
    }

    public static boolean validate(c cVar, c cVar2) {
        if (cVar2 == null) {
            rr.a.a(new NullPointerException("next is null"));
            return false;
        }
        if (cVar == null) {
            return true;
        }
        cVar2.cancel();
        reportSubscriptionSet();
        return false;
    }

    @Override // qt.c
    public void cancel() {
    }

    public static boolean cancel(AtomicReference<c> atomicReference) {
        c andSet;
        c cVar = atomicReference.get();
        b bVar = CANCELLED;
        if (cVar == bVar || (andSet = atomicReference.getAndSet(bVar)) == bVar) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static boolean validate(long j10) {
        if (j10 > 0) {
            return true;
        }
        rr.a.a(new IllegalArgumentException(f.g("n > 0 required but it was ", j10)));
        return false;
    }

    public static boolean setOnce(AtomicReference<c> atomicReference, c cVar, long j10) {
        if (!setOnce(atomicReference, cVar)) {
            return false;
        }
        cVar.request(j10);
        return true;
    }

    @Override // qt.c
    public void request(long j10) {
    }
}
