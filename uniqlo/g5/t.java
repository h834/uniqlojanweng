package g5;

import g5.o;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.k0;

/* compiled from: WorkRequest.kt */
/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final UUID f14620a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final p5.s f14621b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Set<String> f14622c;

    /* compiled from: WorkRequest.kt */
    /* loaded from: classes.dex */
    public static abstract class a<B extends a<B, ?>, W extends t> {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public UUID f14623a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public p5.s f14624b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final LinkedHashSet f14625c;

        public a(@NotNull Class<? extends androidx.work.d> workerClass) {
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
            UUID randomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(randomUUID, "randomUUID()");
            this.f14623a = randomUUID;
            String id2 = this.f14623a.toString();
            Intrinsics.checkNotNullExpressionValue(id2, "id.toString()");
            String workerClassName_ = workerClass.getName();
            Intrinsics.checkNotNullExpressionValue(workerClassName_, "workerClass.name");
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(workerClassName_, "workerClassName_");
            this.f14624b = new p5.s(id2, (s) null, workerClassName_, (String) null, (androidx.work.c) null, (androidx.work.c) null, 0L, 0L, 0L, (d) null, 0, (g5.a) null, 0L, 0L, 0L, 0L, false, (q) null, 0, 0L, 0, 0, 8388602);
            String name = workerClass.getName();
            Intrinsics.checkNotNullExpressionValue(name, "workerClass.name");
            String[] elements = {name};
            Intrinsics.checkNotNullParameter(elements, "elements");
            LinkedHashSet destination = new LinkedHashSet(k0.a(1));
            Intrinsics.checkNotNullParameter(elements, "<this>");
            Intrinsics.checkNotNullParameter(destination, "destination");
            destination.add(elements[0]);
            this.f14625c = destination;
        }

        @NotNull
        public final W a() {
            boolean z10;
            o oVar = new o((o.a) this);
            d dVar = this.f14624b.f27077j;
            boolean z11 = false;
            if (!dVar.a() && !dVar.f14600d && !dVar.f14598b && !dVar.f14599c) {
                z10 = false;
            } else {
                z10 = true;
            }
            p5.s sVar = this.f14624b;
            if (sVar.f27084q) {
                if (!z10) {
                    if (sVar.f27075g <= 0) {
                        z11 = true;
                    }
                    if (!z11) {
                        throw new IllegalArgumentException("Expedited jobs cannot be delayed".toString());
                    }
                } else {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints".toString());
                }
            }
            UUID id2 = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(id2, "randomUUID()");
            Intrinsics.checkNotNullParameter(id2, "id");
            this.f14623a = id2;
            String newId = id2.toString();
            Intrinsics.checkNotNullExpressionValue(newId, "id.toString()");
            p5.s other = this.f14624b;
            Intrinsics.checkNotNullParameter(newId, "newId");
            Intrinsics.checkNotNullParameter(other, "other");
            this.f14624b = new p5.s(newId, other.f27070b, other.f27071c, other.f27072d, new androidx.work.c(other.f27073e), new androidx.work.c(other.f27074f), other.f27075g, other.h, other.f27076i, new d(other.f27077j), other.f27078k, other.f27079l, other.f27080m, other.f27081n, other.f27082o, other.f27083p, other.f27084q, other.f27085r, other.f27086s, other.u, other.f27088v, other.f27089w, 524288);
            return oVar;
        }
    }

    public t(@NotNull UUID id2, @NotNull p5.s workSpec, @NotNull LinkedHashSet tags) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.f14620a = id2;
        this.f14621b = workSpec;
        this.f14622c = tags;
    }
}
