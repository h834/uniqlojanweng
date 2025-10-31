package n4;

import android.content.Context;
import android.content.Intent;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import n4.o;
import org.jetbrains.annotations.NotNull;
import r4.c;

/* compiled from: DatabaseConfiguration.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f23979a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23980b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final c.InterfaceC0399c f23981c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final o.d f23982d;

    /* renamed from: e, reason: collision with root package name */
    public final List<o.b> f23983e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f23984f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final o.c f23985g;

    @NotNull
    public final Executor h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final Executor f23986i;

    /* renamed from: j, reason: collision with root package name */
    public final Intent f23987j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f23988k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f23989l;

    /* renamed from: m, reason: collision with root package name */
    public final Set<Integer> f23990m;

    /* renamed from: n, reason: collision with root package name */
    public final Callable<InputStream> f23991n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final List<Object> f23992o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final List<Object> f23993p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f23994q;

    public b(@NotNull Context context, String str, @NotNull c.InterfaceC0399c sqliteOpenHelperFactory, @NotNull o.d migrationContainer, ArrayList arrayList, boolean z10, @NotNull o.c journalMode, @NotNull Executor queryExecutor, @NotNull Executor transactionExecutor, boolean z11, boolean z12, LinkedHashSet linkedHashSet, @NotNull ArrayList typeConverters, @NotNull ArrayList autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        Intrinsics.checkNotNullParameter(migrationContainer, "migrationContainer");
        Intrinsics.checkNotNullParameter(journalMode, "journalMode");
        Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
        Intrinsics.checkNotNullParameter(transactionExecutor, "transactionExecutor");
        Intrinsics.checkNotNullParameter(typeConverters, "typeConverters");
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        this.f23979a = context;
        this.f23980b = str;
        this.f23981c = sqliteOpenHelperFactory;
        this.f23982d = migrationContainer;
        this.f23983e = arrayList;
        this.f23984f = z10;
        this.f23985g = journalMode;
        this.h = queryExecutor;
        this.f23986i = transactionExecutor;
        this.f23987j = null;
        this.f23988k = z11;
        this.f23989l = z12;
        this.f23990m = linkedHashSet;
        this.f23991n = null;
        this.f23992o = typeConverters;
        this.f23993p = autoMigrationSpecs;
        this.f23994q = false;
    }

    public final boolean a(int i10, int i11) {
        boolean z10;
        Set<Integer> set;
        if (i10 > i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && this.f23989l) {
            return false;
        }
        if (this.f23988k && ((set = this.f23990m) == null || !set.contains(Integer.valueOf(i10)))) {
            return true;
        }
        return false;
    }
}
