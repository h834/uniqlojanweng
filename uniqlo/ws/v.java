package ws;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CancellableContinuationImpl.kt */
/* loaded from: classes2.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final Object f34998a;

    /* renamed from: b, reason: collision with root package name */
    public final j f34999b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1<Throwable, Unit> f35000c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f35001d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f35002e;

    /* JADX WARN: Multi-variable type inference failed */
    public v(Object obj, j jVar, Function1<? super Throwable, Unit> function1, Object obj2, Throwable th2) {
        this.f34998a = obj;
        this.f34999b = jVar;
        this.f35000c = function1;
        this.f35001d = obj2;
        this.f35002e = th2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Throwable] */
    public static v a(v vVar, j jVar, CancellationException cancellationException, int i10) {
        Object obj;
        Function1<Throwable, Unit> function1;
        Object obj2 = null;
        if ((i10 & 1) != 0) {
            obj = vVar.f34998a;
        } else {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            jVar = vVar.f34999b;
        }
        j jVar2 = jVar;
        if ((i10 & 4) != 0) {
            function1 = vVar.f35000c;
        } else {
            function1 = null;
        }
        if ((i10 & 8) != 0) {
            obj2 = vVar.f35001d;
        }
        Object obj3 = obj2;
        CancellationException cancellationException2 = cancellationException;
        if ((i10 & 16) != 0) {
            cancellationException2 = vVar.f35002e;
        }
        vVar.getClass();
        return new v(obj, jVar2, function1, obj3, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (Intrinsics.a(this.f34998a, vVar.f34998a) && Intrinsics.a(this.f34999b, vVar.f34999b) && Intrinsics.a(this.f35000c, vVar.f35000c) && Intrinsics.a(this.f35001d, vVar.f35001d) && Intrinsics.a(this.f35002e, vVar.f35002e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i10 = 0;
        Object obj = this.f34998a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i11 = hashCode * 31;
        j jVar = this.f34999b;
        if (jVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = jVar.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Function1<Throwable, Unit> function1 = this.f35000c;
        if (function1 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = function1.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Object obj2 = this.f35001d;
        if (obj2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = obj2.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Throwable th2 = this.f35002e;
        if (th2 != null) {
            i10 = th2.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        return "CompletedContinuation(result=" + this.f34998a + ", cancelHandler=" + this.f34999b + ", onCancellation=" + this.f35000c + ", idempotentResume=" + this.f35001d + ", cancelCause=" + this.f35002e + ')';
    }

    public /* synthetic */ v(Object obj, j jVar, Function1 function1, CancellationException cancellationException, int i10) {
        this(obj, (i10 & 2) != 0 ? null : jVar, (Function1<? super Throwable, Unit>) ((i10 & 4) != 0 ? null : function1), (Object) null, (i10 & 16) != 0 ? null : cancellationException);
    }
}
