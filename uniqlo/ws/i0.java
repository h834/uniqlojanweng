package ws;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* compiled from: CoroutineStart.kt */
/* loaded from: classes2.dex */
public enum i0 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    /* compiled from: CoroutineStart.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34942a;

        static {
            int[] iArr = new int[i0.values().length];
            try {
                iArr[i0.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i0.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[i0.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[i0.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f34942a = iArr;
        }
    }

    public final <T> void invoke(@NotNull Function1<? super cs.a<? super T>, ? extends Object> function1, @NotNull cs.a<? super T> completion) {
        int i10 = a.f34942a[ordinal()];
        if (i10 == 1) {
            try {
                cs.a c10 = ds.b.c(ds.b.a(function1, completion));
                h.a aVar = yr.h.f37737b;
                bt.j.c(c10, Unit.f21786a, null);
                return;
            } finally {
                h.a aVar2 = yr.h.f37737b;
                completion.resumeWith(yr.i.a(th));
            }
        }
        if (i10 == 2) {
            Intrinsics.checkNotNullParameter(function1, "<this>");
            Intrinsics.checkNotNullParameter(completion, "completion");
            cs.a c11 = ds.b.c(ds.b.a(function1, completion));
            h.a aVar3 = yr.h.f37737b;
            c11.resumeWith(Unit.f21786a);
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        Intrinsics.checkNotNullParameter(completion, "completion");
        try {
            CoroutineContext context = completion.getContext();
            Object b9 = bt.a0.b(context, null);
            try {
                ms.c0.b(1, function1);
                Object invoke = function1.invoke(completion);
                if (invoke != ds.a.COROUTINE_SUSPENDED) {
                    h.a aVar4 = yr.h.f37737b;
                    completion.resumeWith(invoke);
                }
            } finally {
                bt.a0.a(context, b9);
            }
        } catch (Throwable th2) {
        }
    }

    public final boolean isLazy() {
        if (this == LAZY) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R, T> void invoke(@NotNull Function2<? super R, ? super cs.a<? super T>, ? extends Object> function2, R r10, @NotNull cs.a<? super T> completion) {
        int i10 = a.f34942a[ordinal()];
        if (i10 == 1) {
            try {
                cs.a c10 = ds.b.c(ds.b.b(function2, r10, completion));
                h.a aVar = yr.h.f37737b;
                bt.j.c(c10, Unit.f21786a, null);
                return;
            } finally {
                h.a aVar2 = yr.h.f37737b;
                completion.resumeWith(yr.i.a(th));
            }
        }
        if (i10 == 2) {
            Intrinsics.checkNotNullParameter(function2, "<this>");
            Intrinsics.checkNotNullParameter(completion, "completion");
            cs.a c11 = ds.b.c(ds.b.b(function2, r10, completion));
            h.a aVar3 = yr.h.f37737b;
            c11.resumeWith(Unit.f21786a);
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        Intrinsics.checkNotNullParameter(completion, "completion");
        try {
            CoroutineContext context = completion.getContext();
            Object b9 = bt.a0.b(context, null);
            try {
                ms.c0.b(2, function2);
                Object invoke = function2.invoke(r10, completion);
                if (invoke != ds.a.COROUTINE_SUSPENDED) {
                    h.a aVar4 = yr.h.f37737b;
                    completion.resumeWith(invoke);
                }
            } finally {
                bt.a0.a(context, b9);
            }
        } catch (Throwable th2) {
        }
    }

    public static /* synthetic */ void isLazy$annotations() {
    }
}
