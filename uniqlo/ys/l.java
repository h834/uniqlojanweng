package ys;

import at.f;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.UndeliveredElementException;
import ms.z;
import org.jetbrains.annotations.NotNull;
import ws.q2;
import ys.j;

/* compiled from: ConflatedBufferedChannel.kt */
/* loaded from: classes2.dex */
public final class l<E> extends b<E> {

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final a f37806t;

    public l(int i10, @NotNull a aVar, Function1<? super E, Unit> function1) {
        super(i10, function1);
        boolean z10;
        this.f37806t = aVar;
        if (aVar != a.SUSPEND) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 >= 1) {
            } else {
                throw new IllegalArgumentException(androidx.activity.b.c("Buffered channel capacity must be at least 1, but ", i10, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + z.a(b.class).b() + " instead").toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ee, code lost:
    
        return kotlin.Unit.f21786a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object M(E e10, boolean z10) {
        k kVar;
        j.a aVar;
        q2 q2Var;
        Function1<E, Unit> function1;
        UndeliveredElementException b9;
        if (this.f37806t == a.DROP_LATEST) {
            Object l10 = super.l(e10);
            if (!(!(l10 instanceof j.b)) && !(l10 instanceof j.a)) {
                if (z10 && (function1 = this.f37764b) != null && (b9 = bt.j.b(function1, e10, null)) != null) {
                    throw b9;
                }
                return Unit.f21786a;
            }
            return l10;
        }
        Object obj = e.f37782d;
        k kVar2 = (k) b.f37758i.get(this);
        while (true) {
            long andIncrement = b.f37754c.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean x10 = x(andIncrement, false);
            int i10 = e.f37780b;
            long j11 = i10;
            long j12 = j10 / j11;
            int i11 = (int) (j10 % j11);
            if (kVar2.f7008c != j12) {
                k a10 = b.a(this, j12, kVar2);
                if (a10 == null) {
                    if (x10) {
                        aVar = new j.a(u());
                        break;
                    }
                } else {
                    kVar = a10;
                }
            } else {
                kVar = kVar2;
            }
            int b10 = b.b(this, kVar, i11, e10, j10, obj, x10);
            if (b10 != 0) {
                if (b10 == 1) {
                    break;
                }
                if (b10 != 2) {
                    if (b10 != 3) {
                        if (b10 != 4) {
                            if (b10 == 5) {
                                kVar.a();
                            }
                            kVar2 = kVar;
                        } else {
                            if (j10 < t()) {
                                kVar.a();
                            }
                            aVar = new j.a(u());
                        }
                    } else {
                        throw new IllegalStateException("unexpected".toString());
                    }
                } else if (x10) {
                    kVar.h();
                    aVar = new j.a(u());
                } else {
                    if (obj instanceof q2) {
                        q2Var = (q2) obj;
                    } else {
                        q2Var = null;
                    }
                    if (q2Var != null) {
                        q2Var.e(kVar, i11 + i10);
                    }
                    n((kVar.f7008c * j11) + i11);
                    return Unit.f21786a;
                }
            } else {
                kVar.a();
                break;
            }
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ys.b, ys.t
    public final Object g(IndexedValue indexedValue, @NotNull f.a.C0065a.C0066a c0066a) {
        UndeliveredElementException b9;
        Object M = M(indexedValue, true);
        boolean z10 = M instanceof j.a;
        if (z10) {
            if (z10) {
            }
            Function1<E, Unit> function1 = this.f37764b;
            if (function1 != null && (b9 = bt.j.b(function1, indexedValue, null)) != null) {
                yr.a.a(b9, u());
                throw b9;
            }
            throw u();
        }
        return Unit.f21786a;
    }

    @Override // ys.b, ys.t
    @NotNull
    public final Object l(E e10) {
        return M(e10, false);
    }

    @Override // ys.b
    public final boolean z() {
        if (this.f37806t == a.DROP_OLDEST) {
            return true;
        }
        return false;
    }
}
