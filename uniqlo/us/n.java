package us;

import java.util.Iterator;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Iterables.kt */
/* loaded from: classes2.dex */
public final class n implements Iterable<Object>, ns.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Sequence f32809a;

    public n(kotlin.text.b bVar) {
        this.f32809a = bVar;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<Object> iterator() {
        return this.f32809a.iterator();
    }
}
