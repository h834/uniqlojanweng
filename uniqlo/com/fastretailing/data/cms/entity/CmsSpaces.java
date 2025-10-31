package com.fastretailing.data.cms.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsSpaces.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsSpaces {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CmsSpaces[] $VALUES;

    @b("xxs")
    public static final CmsSpaces XXS = new CmsSpaces("XXS", 0);

    @b("xs")
    public static final CmsSpaces XS = new CmsSpaces("XS", 1);

    @b("s")
    public static final CmsSpaces S = new CmsSpaces("S", 2);

    @b("m")
    public static final CmsSpaces M = new CmsSpaces("M", 3);

    @b("l")
    public static final CmsSpaces L = new CmsSpaces("L", 4);

    @b("xl")
    public static final CmsSpaces XL = new CmsSpaces("XL", 5);

    @b("xxl")
    public static final CmsSpaces XXL = new CmsSpaces("XXL", 6);

    @b("xxxl")
    public static final CmsSpaces XXXL = new CmsSpaces("XXXL", 7);

    private static final /* synthetic */ CmsSpaces[] $values() {
        return new CmsSpaces[]{XXS, XS, S, M, L, XL, XXL, XXXL};
    }

    static {
        CmsSpaces[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private CmsSpaces(String str, int i10) {
    }

    @NotNull
    public static a<CmsSpaces> getEntries() {
        return $ENTRIES;
    }

    public static CmsSpaces valueOf(String str) {
        return (CmsSpaces) Enum.valueOf(CmsSpaces.class, str);
    }

    public static CmsSpaces[] values() {
        return (CmsSpaces[]) $VALUES.clone();
    }
}
