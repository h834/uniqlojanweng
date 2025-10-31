package sq;

import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SubscriptionHelper.java */
/* loaded from: classes2.dex */
public enum g implements qt.c {
    CANCELLED;

    public static void deferredRequest(AtomicReference<qt.c> atomicReference, AtomicLong atomicLong, long j10) {
        qt.c cVar = atomicReference.get();
        if (cVar != null) {
            cVar.request(j10);
            return;
        }
        if (validate(j10)) {
            fe.b.d(atomicLong, j10);
            qt.c cVar2 = atomicReference.get();
            if (cVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    cVar2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<qt.c> atomicReference, AtomicLong atomicLong, qt.c cVar) {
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

    public static boolean isCancelled(qt.c cVar) {
        if (cVar == CANCELLED) {
            return true;
        }
        return false;
    }

    public static boolean replace(AtomicReference<qt.c> atomicReference, qt.c cVar) {
        boolean z10;
        do {
            qt.c cVar2 = atomicReference.get();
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
        uq.a.b(new ProtocolViolationException(a0.f.g("More produced than requested: ", j10)));
    }

    public static void reportSubscriptionSet() {
        uq.a.b(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<qt.c> atomicReference, qt.c cVar) {
        qt.c cVar2;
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

    public static boolean setOnce(AtomicReference<qt.c> atomicReference, qt.c cVar) {
        boolean z10;
        if (cVar == null) {
            throw new NullPointerException("s is null");
        }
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

    public static boolean validate(qt.c cVar, qt.c cVar2) {
        if (cVar2 == null) {
            uq.a.b(new NullPointerException("next is null"));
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

    public static boolean cancel(AtomicReference<qt.c> atomicReference) {
        qt.c andSet;
        qt.c cVar = atomicReference.get();
        g gVar = CANCELLED;
        if (cVar == gVar || (andSet = atomicReference.getAndSet(gVar)) == gVar) {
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
        uq.a.b(new IllegalArgumentException(a0.f.g("n > 0 required but it was ", j10)));
        return false;
    }

    public static boolean setOnce(AtomicReference<qt.c> atomicReference, qt.c cVar, long j10) {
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
