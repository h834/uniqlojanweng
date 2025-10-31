package sk;

import com.fastretailing.data.cms.entity.CmsDataType;
import com.fastretailing.data.cms.entity.CmsProductIdsAndColors;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class y1 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    public final String f31132a;

    /* renamed from: b, reason: collision with root package name */
    public final String f31133b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<xl.n> f31134c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f31135d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f31136e;

    /* renamed from: f, reason: collision with root package name */
    public final String f31137f;

    /* renamed from: g, reason: collision with root package name */
    public final CmsProductIdsAndColors f31138g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final CmsDataType f31139i;

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<xl.e1> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final xl.e1 invoke() {
            y yVar;
            y.a aVar = y.Companion;
            String str = y1.this.f31132a;
            aVar.getClass();
            y[] values = y.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    yVar = values[i10];
                    if (Intrinsics.a(yVar.getKey(), str)) {
                        break;
                    }
                    i10++;
                } else {
                    yVar = null;
                    break;
                }
            }
            if (yVar == null) {
                yVar = y.USER;
            }
            return yVar.getValue();
        }
    }

    public y1(String str, String str2, @NotNull List<xl.n> styleList, @NotNull String analyticsEventCategory, @NotNull String analyticsEventLabel, String str3, CmsProductIdsAndColors cmsProductIdsAndColors, String str4, CmsDataType cmsDataType) {
        Intrinsics.checkNotNullParameter(styleList, "styleList");
        Intrinsics.checkNotNullParameter(analyticsEventCategory, "analyticsEventCategory");
        Intrinsics.checkNotNullParameter(analyticsEventLabel, "analyticsEventLabel");
        this.f31132a = str;
        this.f31133b = str2;
        this.f31134c = styleList;
        this.f31135d = analyticsEventCategory;
        this.f31136e = analyticsEventLabel;
        this.f31137f = str3;
        this.f31138g = cmsProductIdsAndColors;
        this.h = str4;
        this.f31139i = cmsDataType;
        yr.e.a(new a());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        if (Intrinsics.a(this.f31132a, y1Var.f31132a) && Intrinsics.a(this.f31133b, y1Var.f31133b) && Intrinsics.a(this.f31134c, y1Var.f31134c) && Intrinsics.a(this.f31135d, y1Var.f31135d) && Intrinsics.a(this.f31136e, y1Var.f31136e) && Intrinsics.a(this.f31137f, y1Var.f31137f) && Intrinsics.a(this.f31138g, y1Var.f31138g) && Intrinsics.a(this.h, y1Var.h) && this.f31139i == y1Var.f31139i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int i10 = 0;
        String str = this.f31132a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f31133b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int d5 = a0.a.d(this.f31136e, a0.a.d(this.f31135d, a2.p.c(this.f31134c, (i11 + hashCode2) * 31, 31), 31), 31);
        String str3 = this.f31137f;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i12 = (d5 + hashCode3) * 31;
        CmsProductIdsAndColors cmsProductIdsAndColors = this.f31138g;
        if (cmsProductIdsAndColors == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = cmsProductIdsAndColors.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        String str4 = this.h;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        CmsDataType cmsDataType = this.f31139i;
        if (cmsDataType != null) {
            i10 = cmsDataType.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        return "StylingData(type=" + this.f31132a + ", styleIds=" + this.f31133b + ", styleList=" + this.f31134c + ", analyticsEventCategory=" + this.f31135d + ", analyticsEventLabel=" + this.f31136e + ", filterType=" + this.f31137f + ", productIdAndColor=" + this.f31138g + ", hashTags=" + this.h + ", dataType=" + this.f31139i + ")";
    }
}
