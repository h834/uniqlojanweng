package r6;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* compiled from: ModelLoader.java */
/* loaded from: classes.dex */
public interface o<Model, Data> {

    /* compiled from: ModelLoader.java */
    /* loaded from: classes.dex */
    public static class a<Data> {

        /* renamed from: a, reason: collision with root package name */
        public final k6.e f29079a;

        /* renamed from: b, reason: collision with root package name */
        public final List<k6.e> f29080b;

        /* renamed from: c, reason: collision with root package name */
        public final l6.d<Data> f29081c;

        public a() {
            throw null;
        }

        public a(@NonNull k6.e eVar, @NonNull l6.d<Data> dVar) {
            List<k6.e> emptyList = Collections.emptyList();
            h7.j.b(eVar);
            this.f29079a = eVar;
            h7.j.b(emptyList);
            this.f29080b = emptyList;
            h7.j.b(dVar);
            this.f29081c = dVar;
        }
    }

    a<Data> a(@NonNull Model model, int i10, int i11, @NonNull k6.g gVar);

    boolean b(@NonNull Model model);
}
