package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.annotation.NonNull;
import com.bumptech.glide.c;
import java.util.List;
import java.util.Map;
import n6.m;

/* compiled from: GlideContext.java */
/* loaded from: classes.dex */
public final class f extends ContextWrapper {

    /* renamed from: k, reason: collision with root package name */
    public static final b f7887k = new b();

    /* renamed from: a, reason: collision with root package name */
    public final o6.b f7888a;

    /* renamed from: b, reason: collision with root package name */
    public final Registry f7889b;

    /* renamed from: c, reason: collision with root package name */
    public final a7.g f7890c;

    /* renamed from: d, reason: collision with root package name */
    public final c.a f7891d;

    /* renamed from: e, reason: collision with root package name */
    public final List<d7.d<Object>> f7892e;

    /* renamed from: f, reason: collision with root package name */
    public final Map<Class<?>, k<?, ?>> f7893f;

    /* renamed from: g, reason: collision with root package name */
    public final m f7894g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final int f7895i;

    /* renamed from: j, reason: collision with root package name */
    public d7.e f7896j;

    public f(@NonNull Context context, @NonNull o6.b bVar, @NonNull Registry registry, @NonNull a7.g gVar, @NonNull c.a aVar, @NonNull w.b bVar2, @NonNull List list, @NonNull m mVar, int i10) {
        super(context.getApplicationContext());
        this.f7888a = bVar;
        this.f7889b = registry;
        this.f7890c = gVar;
        this.f7891d = aVar;
        this.f7892e = list;
        this.f7893f = bVar2;
        this.f7894g = mVar;
        this.h = false;
        this.f7895i = i10;
    }
}
