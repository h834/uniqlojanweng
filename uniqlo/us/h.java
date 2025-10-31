package us;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import ws.t1;

/* compiled from: Sequences.kt */
/* loaded from: classes2.dex */
public final class h implements Sequence<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f32807a;

    public h(t1.g gVar) {
        this.f32807a = gVar;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public final Iterator<Object> iterator() {
        Function2 block = this.f32807a;
        Intrinsics.checkNotNullParameter(block, "block");
        f fVar = new f();
        fVar.f32806c = ds.b.b(block, fVar, fVar);
        return fVar;
    }
}
