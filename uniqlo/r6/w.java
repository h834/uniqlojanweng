package r6;

import androidx.annotation.NonNull;
import l6.d;
import r6.o;

/* compiled from: UnitModelLoader.java */
/* loaded from: classes.dex */
public final class w<Model> implements o<Model, Model> {

    /* renamed from: a, reason: collision with root package name */
    public static final w<?> f29112a = new w<>();

    /* compiled from: UnitModelLoader.java */
    /* loaded from: classes.dex */
    public static class a<Model> implements p<Model, Model> {

        /* renamed from: a, reason: collision with root package name */
        public static final a<?> f29113a = new a<>();

        @Deprecated
        public a() {
        }

        @Override // r6.p
        @NonNull
        public final o<Model, Model> b(s sVar) {
            return w.f29112a;
        }
    }

    @Deprecated
    public w() {
    }

    @Override // r6.o
    public final o.a<Model> a(@NonNull Model model, int i10, int i11, @NonNull k6.g gVar) {
        return new o.a<>(new g7.d(model), new b(model));
    }

    @Override // r6.o
    public final boolean b(@NonNull Model model) {
        return true;
    }

    /* compiled from: UnitModelLoader.java */
    /* loaded from: classes.dex */
    public static class b<Model> implements l6.d<Model> {

        /* renamed from: a, reason: collision with root package name */
        public final Model f29114a;

        public b(Model model) {
            this.f29114a = model;
        }

        @Override // l6.d
        @NonNull
        public final Class<Model> a() {
            return (Class<Model>) this.f29114a.getClass();
        }

        @Override // l6.d
        public final void c(@NonNull com.bumptech.glide.h hVar, @NonNull d.a<? super Model> aVar) {
            aVar.f(this.f29114a);
        }

        @Override // l6.d
        @NonNull
        public final k6.a e() {
            return k6.a.LOCAL;
        }

        @Override // l6.d
        public final void b() {
        }

        @Override // l6.d
        public final void cancel() {
        }
    }
}
