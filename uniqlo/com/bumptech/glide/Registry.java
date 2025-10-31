package com.bumptech.glide;

import androidx.annotation.NonNull;
import c7.e;
import c7.f;
import i7.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import l6.e;
import r6.o;
import r6.p;
import r6.q;
import r6.s;
import z6.f;

/* loaded from: classes.dex */
public final class Registry {

    /* renamed from: a, reason: collision with root package name */
    public final q f7853a;

    /* renamed from: b, reason: collision with root package name */
    public final c7.a f7854b;

    /* renamed from: c, reason: collision with root package name */
    public final c7.e f7855c;

    /* renamed from: d, reason: collision with root package name */
    public final c7.f f7856d;

    /* renamed from: e, reason: collision with root package name */
    public final l6.f f7857e;

    /* renamed from: f, reason: collision with root package name */
    public final z6.f f7858f;

    /* renamed from: g, reason: collision with root package name */
    public final c7.b f7859g;
    public final c7.d h = new c7.d();

    /* renamed from: i, reason: collision with root package name */
    public final c7.c f7860i = new c7.c();

    /* renamed from: j, reason: collision with root package name */
    public final a.c f7861j;

    /* loaded from: classes.dex */
    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    /* loaded from: classes.dex */
    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m4, @NonNull List<o<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m4);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* loaded from: classes.dex */
    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* loaded from: classes.dex */
    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        a.c cVar = new a.c(new u0.f(20), new i7.b(), new i7.c());
        this.f7861j = cVar;
        this.f7853a = new q(cVar);
        this.f7854b = new c7.a();
        c7.e eVar = new c7.e();
        this.f7855c = eVar;
        this.f7856d = new c7.f();
        this.f7857e = new l6.f();
        this.f7858f = new z6.f();
        this.f7859g = new c7.b();
        List asList = Arrays.asList("Gif", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(asList.size());
        arrayList.addAll(asList);
        arrayList.add(0, "legacy_prepend_all");
        arrayList.add("legacy_append");
        synchronized (eVar) {
            ArrayList arrayList2 = new ArrayList(eVar.f7215a);
            eVar.f7215a.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                eVar.f7215a.add((String) it.next());
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (!arrayList.contains(str)) {
                    eVar.f7215a.add(str);
                }
            }
        }
    }

    @NonNull
    public final void a(@NonNull Class cls, @NonNull Class cls2, @NonNull p pVar) {
        q qVar = this.f7853a;
        synchronized (qVar) {
            s sVar = qVar.f29082a;
            synchronized (sVar) {
                s.b bVar = new s.b(cls, cls2, pVar);
                ArrayList arrayList = sVar.f29097a;
                arrayList.add(arrayList.size(), bVar);
            }
            qVar.f29083b.f29084a.clear();
        }
    }

    @NonNull
    public final void b(@NonNull Class cls, @NonNull k6.j jVar) {
        c7.f fVar = this.f7856d;
        synchronized (fVar) {
            fVar.f7220a.add(new f.a(cls, jVar));
        }
    }

    @NonNull
    public final void c(@NonNull k6.i iVar, @NonNull Class cls, @NonNull Class cls2, @NonNull String str) {
        c7.e eVar = this.f7855c;
        synchronized (eVar) {
            eVar.a(str).add(new e.a<>(cls, cls2, iVar));
        }
    }

    @NonNull
    public final ArrayList d() {
        ArrayList arrayList;
        c7.b bVar = this.f7859g;
        synchronized (bVar) {
            arrayList = bVar.f7209a;
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new NoImageHeaderParserException();
    }

    @NonNull
    public final <Model> List<o<Model, ?>> e(@NonNull Model model) {
        List<o<Model, ?>> list;
        q qVar = this.f7853a;
        qVar.getClass();
        Class<?> cls = model.getClass();
        synchronized (qVar) {
            q.a.C0405a c0405a = (q.a.C0405a) qVar.f29083b.f29084a.get(cls);
            if (c0405a == null) {
                list = null;
            } else {
                list = c0405a.f29085a;
            }
            if (list == null) {
                list = Collections.unmodifiableList(qVar.f29082a.a(cls));
                if (((q.a.C0405a) qVar.f29083b.f29084a.put(cls, new q.a.C0405a(list))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (!list.isEmpty()) {
            int size = list.size();
            List<o<Model, ?>> emptyList = Collections.emptyList();
            boolean z10 = true;
            for (int i10 = 0; i10 < size; i10++) {
                o<Model, ?> oVar = list.get(i10);
                if (oVar.b(model)) {
                    if (z10) {
                        emptyList = new ArrayList<>(size - i10);
                        z10 = false;
                    }
                    emptyList.add(oVar);
                }
            }
            if (!emptyList.isEmpty()) {
                return emptyList;
            }
            throw new NoModelLoaderAvailableException(model, list);
        }
        throw new NoModelLoaderAvailableException(model);
    }

    @NonNull
    public final void f(@NonNull Class cls, @NonNull Class cls2, @NonNull z6.e eVar) {
        z6.f fVar = this.f7858f;
        synchronized (fVar) {
            fVar.f38079a.add(new f.a(cls, cls2, eVar));
        }
    }

    @NonNull
    public final void g(@NonNull e.a aVar) {
        l6.f fVar = this.f7857e;
        synchronized (fVar) {
            fVar.f22204a.put(aVar.a(), aVar);
        }
    }
}
