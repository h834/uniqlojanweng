package com.uniqlo.ja.catalogue.util;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import fe.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;

/* compiled from: HyperionCrashProcessContentProvider.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HyperionCrashProcessContentProvider extends ContentProvider {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f10812a;

    /* compiled from: HyperionCrashProcessContentProvider.kt */
    /* loaded from: classes2.dex */
    public static final class a extends j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            boolean z10 = HyperionCrashProcessContentProvider.f10812a;
            Context context = HyperionCrashProcessContentProvider.this.getContext();
            if (context != null) {
                f.h(context);
                return Unit.f21786a;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(@NotNull Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(@NotNull Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        a action = new a();
        Intrinsics.checkNotNullParameter(action, "action");
        if (!f10812a) {
            action.invoke();
            f10812a = true;
            return false;
        }
        return false;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(@NotNull Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(@NotNull Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }
}
