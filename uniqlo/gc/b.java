package gc;

import ac.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.NonNull;
import bd.c;
import com.uniqlo.sg.catalogue.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import xc.k;

/* compiled from: BadgeState.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final a f14717a;

    /* renamed from: b, reason: collision with root package name */
    public final a f14718b = new a();

    /* renamed from: c, reason: collision with root package name */
    public final float f14719c;

    /* renamed from: d, reason: collision with root package name */
    public final float f14720d;

    /* renamed from: e, reason: collision with root package name */
    public final float f14721e;

    /* renamed from: f, reason: collision with root package name */
    public final float f14722f;

    /* renamed from: g, reason: collision with root package name */
    public final float f14723g;
    public final float h;

    /* renamed from: i, reason: collision with root package name */
    public final int f14724i;

    /* renamed from: j, reason: collision with root package name */
    public final int f14725j;

    /* renamed from: k, reason: collision with root package name */
    public final int f14726k;

    public b(Context context) {
        AttributeSet attributeSet;
        int i10;
        int i11;
        boolean z10;
        int intValue;
        int intValue2;
        int intValue3;
        int intValue4;
        int intValue5;
        int intValue6;
        int intValue7;
        int intValue8;
        int intValue9;
        int intValue10;
        int intValue11;
        int intValue12;
        int intValue13;
        int intValue14;
        int intValue15;
        int intValue16;
        boolean booleanValue;
        int next;
        a aVar = new a();
        int i12 = aVar.f14727a;
        if (i12 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i12);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next == 2) {
                    if (TextUtils.equals(xml.getName(), "badge")) {
                        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                        i10 = asAttributeSet.getStyleAttribute();
                        attributeSet = asAttributeSet;
                    } else {
                        throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                    }
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } catch (IOException | XmlPullParserException e10) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i12));
                notFoundException.initCause(e10);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            i10 = 0;
        }
        if (i10 == 0) {
            i11 = 2132018400;
        } else {
            i11 = i10;
        }
        TypedArray d5 = k.d(context, attributeSet, g.f456f, R.attr.badgeStyle, i11, new int[0]);
        Resources resources = context.getResources();
        this.f14719c = d5.getDimensionPixelSize(4, -1);
        this.f14724i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.f14725j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f14720d = d5.getDimensionPixelSize(14, -1);
        this.f14721e = d5.getDimension(12, resources.getDimension(R.dimen.m3_badge_size));
        this.f14723g = d5.getDimension(17, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f14722f = d5.getDimension(3, resources.getDimension(R.dimen.m3_badge_size));
        this.h = d5.getDimension(13, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f14726k = d5.getInt(24, 1);
        a aVar2 = this.f14718b;
        int i13 = aVar.f14735q;
        aVar2.f14735q = i13 == -2 ? 255 : i13;
        int i14 = aVar.f14737s;
        if (i14 != -2) {
            aVar2.f14737s = i14;
        } else if (d5.hasValue(23)) {
            this.f14718b.f14737s = d5.getInt(23, 0);
        } else {
            this.f14718b.f14737s = -1;
        }
        String str = aVar.f14736r;
        if (str != null) {
            this.f14718b.f14736r = str;
        } else if (d5.hasValue(7)) {
            this.f14718b.f14736r = d5.getString(7);
        }
        a aVar3 = this.f14718b;
        aVar3.f14740w = aVar.f14740w;
        CharSequence charSequence = aVar.f14741x;
        aVar3.f14741x = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        a aVar4 = this.f14718b;
        int i15 = aVar.f14742y;
        aVar4.f14742y = i15 == 0 ? R.plurals.mtrl_badge_content_description : i15;
        int i16 = aVar.f14743z;
        aVar4.f14743z = i16 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i16;
        Boolean bool = aVar.B;
        if (bool != null && !bool.booleanValue()) {
            z10 = false;
        } else {
            z10 = true;
        }
        aVar4.B = Boolean.valueOf(z10);
        a aVar5 = this.f14718b;
        int i17 = aVar.f14738t;
        aVar5.f14738t = i17 == -2 ? d5.getInt(21, -2) : i17;
        a aVar6 = this.f14718b;
        int i18 = aVar.u;
        aVar6.u = i18 == -2 ? d5.getInt(22, -2) : i18;
        a aVar7 = this.f14718b;
        Integer num = aVar.f14731e;
        if (num == null) {
            intValue = d5.getResourceId(5, 2132017719);
        } else {
            intValue = num.intValue();
        }
        aVar7.f14731e = Integer.valueOf(intValue);
        a aVar8 = this.f14718b;
        Integer num2 = aVar.f14732f;
        if (num2 == null) {
            intValue2 = d5.getResourceId(6, 0);
        } else {
            intValue2 = num2.intValue();
        }
        aVar8.f14732f = Integer.valueOf(intValue2);
        a aVar9 = this.f14718b;
        Integer num3 = aVar.f14733i;
        if (num3 == null) {
            intValue3 = d5.getResourceId(15, 2132017719);
        } else {
            intValue3 = num3.intValue();
        }
        aVar9.f14733i = Integer.valueOf(intValue3);
        a aVar10 = this.f14718b;
        Integer num4 = aVar.f14734p;
        if (num4 == null) {
            intValue4 = d5.getResourceId(16, 0);
        } else {
            intValue4 = num4.intValue();
        }
        aVar10.f14734p = Integer.valueOf(intValue4);
        a aVar11 = this.f14718b;
        Integer num5 = aVar.f14728b;
        if (num5 == null) {
            intValue5 = c.a(context, d5, 1).getDefaultColor();
        } else {
            intValue5 = num5.intValue();
        }
        aVar11.f14728b = Integer.valueOf(intValue5);
        a aVar12 = this.f14718b;
        Integer num6 = aVar.f14730d;
        if (num6 == null) {
            intValue6 = d5.getResourceId(8, 2132017889);
        } else {
            intValue6 = num6.intValue();
        }
        aVar12.f14730d = Integer.valueOf(intValue6);
        Integer num7 = aVar.f14729c;
        if (num7 != null) {
            this.f14718b.f14729c = num7;
        } else if (d5.hasValue(9)) {
            this.f14718b.f14729c = Integer.valueOf(c.a(context, d5, 9).getDefaultColor());
        } else {
            int intValue17 = this.f14718b.f14730d.intValue();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(intValue17, g.R);
            obtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList a10 = c.a(context, obtainStyledAttributes, 3);
            c.a(context, obtainStyledAttributes, 4);
            c.a(context, obtainStyledAttributes, 5);
            obtainStyledAttributes.getInt(2, 0);
            obtainStyledAttributes.getInt(1, 1);
            int i19 = obtainStyledAttributes.hasValue(12) ? 12 : 10;
            obtainStyledAttributes.getResourceId(i19, 0);
            obtainStyledAttributes.getString(i19);
            obtainStyledAttributes.getBoolean(14, false);
            c.a(context, obtainStyledAttributes, 6);
            obtainStyledAttributes.getFloat(7, 0.0f);
            obtainStyledAttributes.getFloat(8, 0.0f);
            obtainStyledAttributes.getFloat(9, 0.0f);
            obtainStyledAttributes.recycle();
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(intValue17, g.H);
            obtainStyledAttributes2.hasValue(0);
            obtainStyledAttributes2.getFloat(0, 0.0f);
            obtainStyledAttributes2.recycle();
            this.f14718b.f14729c = Integer.valueOf(a10.getDefaultColor());
        }
        a aVar13 = this.f14718b;
        Integer num8 = aVar.A;
        if (num8 == null) {
            intValue7 = d5.getInt(2, 8388661);
        } else {
            intValue7 = num8.intValue();
        }
        aVar13.A = Integer.valueOf(intValue7);
        a aVar14 = this.f14718b;
        Integer num9 = aVar.C;
        if (num9 == null) {
            intValue8 = d5.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding));
        } else {
            intValue8 = num9.intValue();
        }
        aVar14.C = Integer.valueOf(intValue8);
        a aVar15 = this.f14718b;
        Integer num10 = aVar.D;
        if (num10 == null) {
            intValue9 = d5.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding));
        } else {
            intValue9 = num10.intValue();
        }
        aVar15.D = Integer.valueOf(intValue9);
        a aVar16 = this.f14718b;
        Integer num11 = aVar.E;
        if (num11 == null) {
            intValue10 = d5.getDimensionPixelOffset(18, 0);
        } else {
            intValue10 = num11.intValue();
        }
        aVar16.E = Integer.valueOf(intValue10);
        a aVar17 = this.f14718b;
        Integer num12 = aVar.F;
        if (num12 == null) {
            intValue11 = d5.getDimensionPixelOffset(25, 0);
        } else {
            intValue11 = num12.intValue();
        }
        aVar17.F = Integer.valueOf(intValue11);
        a aVar18 = this.f14718b;
        Integer num13 = aVar.G;
        if (num13 == null) {
            intValue12 = d5.getDimensionPixelOffset(19, aVar18.E.intValue());
        } else {
            intValue12 = num13.intValue();
        }
        aVar18.G = Integer.valueOf(intValue12);
        a aVar19 = this.f14718b;
        Integer num14 = aVar.H;
        if (num14 == null) {
            intValue13 = d5.getDimensionPixelOffset(26, aVar19.F.intValue());
        } else {
            intValue13 = num14.intValue();
        }
        aVar19.H = Integer.valueOf(intValue13);
        a aVar20 = this.f14718b;
        Integer num15 = aVar.K;
        if (num15 == null) {
            intValue14 = d5.getDimensionPixelOffset(20, 0);
        } else {
            intValue14 = num15.intValue();
        }
        aVar20.K = Integer.valueOf(intValue14);
        a aVar21 = this.f14718b;
        Integer num16 = aVar.I;
        if (num16 == null) {
            intValue15 = 0;
        } else {
            intValue15 = num16.intValue();
        }
        aVar21.I = Integer.valueOf(intValue15);
        a aVar22 = this.f14718b;
        Integer num17 = aVar.J;
        if (num17 == null) {
            intValue16 = 0;
        } else {
            intValue16 = num17.intValue();
        }
        aVar22.J = Integer.valueOf(intValue16);
        a aVar23 = this.f14718b;
        Boolean bool2 = aVar.L;
        if (bool2 == null) {
            booleanValue = d5.getBoolean(0, false);
        } else {
            booleanValue = bool2.booleanValue();
        }
        aVar23.L = Boolean.valueOf(booleanValue);
        d5.recycle();
        Locale locale = aVar.f14739v;
        if (locale == null) {
            this.f14718b.f14739v = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f14718b.f14739v = locale;
        }
        this.f14717a = aVar;
    }

    /* compiled from: BadgeState.java */
    /* loaded from: classes2.dex */
    public static final class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0197a();
        public Integer A;
        public Boolean B;
        public Integer C;
        public Integer D;
        public Integer E;
        public Integer F;
        public Integer G;
        public Integer H;
        public Integer I;
        public Integer J;
        public Integer K;
        public Boolean L;

        /* renamed from: a, reason: collision with root package name */
        public int f14727a;

        /* renamed from: b, reason: collision with root package name */
        public Integer f14728b;

        /* renamed from: c, reason: collision with root package name */
        public Integer f14729c;

        /* renamed from: d, reason: collision with root package name */
        public Integer f14730d;

        /* renamed from: e, reason: collision with root package name */
        public Integer f14731e;

        /* renamed from: f, reason: collision with root package name */
        public Integer f14732f;

        /* renamed from: i, reason: collision with root package name */
        public Integer f14733i;

        /* renamed from: p, reason: collision with root package name */
        public Integer f14734p;

        /* renamed from: q, reason: collision with root package name */
        public int f14735q;

        /* renamed from: r, reason: collision with root package name */
        public String f14736r;

        /* renamed from: s, reason: collision with root package name */
        public int f14737s;

        /* renamed from: t, reason: collision with root package name */
        public int f14738t;
        public int u;

        /* renamed from: v, reason: collision with root package name */
        public Locale f14739v;

        /* renamed from: w, reason: collision with root package name */
        public CharSequence f14740w;

        /* renamed from: x, reason: collision with root package name */
        public CharSequence f14741x;

        /* renamed from: y, reason: collision with root package name */
        public int f14742y;

        /* renamed from: z, reason: collision with root package name */
        public int f14743z;

        /* compiled from: BadgeState.java */
        /* renamed from: gc.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0197a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            @NonNull
            public final a createFromParcel(@NonNull Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a() {
            this.f14735q = 255;
            this.f14737s = -2;
            this.f14738t = -2;
            this.u = -2;
            this.B = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            String str;
            parcel.writeInt(this.f14727a);
            parcel.writeSerializable(this.f14728b);
            parcel.writeSerializable(this.f14729c);
            parcel.writeSerializable(this.f14730d);
            parcel.writeSerializable(this.f14731e);
            parcel.writeSerializable(this.f14732f);
            parcel.writeSerializable(this.f14733i);
            parcel.writeSerializable(this.f14734p);
            parcel.writeInt(this.f14735q);
            parcel.writeString(this.f14736r);
            parcel.writeInt(this.f14737s);
            parcel.writeInt(this.f14738t);
            parcel.writeInt(this.u);
            CharSequence charSequence = this.f14740w;
            String str2 = null;
            if (charSequence != null) {
                str = charSequence.toString();
            } else {
                str = null;
            }
            parcel.writeString(str);
            CharSequence charSequence2 = this.f14741x;
            if (charSequence2 != null) {
                str2 = charSequence2.toString();
            }
            parcel.writeString(str2);
            parcel.writeInt(this.f14742y);
            parcel.writeSerializable(this.A);
            parcel.writeSerializable(this.C);
            parcel.writeSerializable(this.D);
            parcel.writeSerializable(this.E);
            parcel.writeSerializable(this.F);
            parcel.writeSerializable(this.G);
            parcel.writeSerializable(this.H);
            parcel.writeSerializable(this.K);
            parcel.writeSerializable(this.I);
            parcel.writeSerializable(this.J);
            parcel.writeSerializable(this.B);
            parcel.writeSerializable(this.f14739v);
            parcel.writeSerializable(this.L);
        }

        public a(@NonNull Parcel parcel) {
            this.f14735q = 255;
            this.f14737s = -2;
            this.f14738t = -2;
            this.u = -2;
            this.B = Boolean.TRUE;
            this.f14727a = parcel.readInt();
            this.f14728b = (Integer) parcel.readSerializable();
            this.f14729c = (Integer) parcel.readSerializable();
            this.f14730d = (Integer) parcel.readSerializable();
            this.f14731e = (Integer) parcel.readSerializable();
            this.f14732f = (Integer) parcel.readSerializable();
            this.f14733i = (Integer) parcel.readSerializable();
            this.f14734p = (Integer) parcel.readSerializable();
            this.f14735q = parcel.readInt();
            this.f14736r = parcel.readString();
            this.f14737s = parcel.readInt();
            this.f14738t = parcel.readInt();
            this.u = parcel.readInt();
            this.f14740w = parcel.readString();
            this.f14741x = parcel.readString();
            this.f14742y = parcel.readInt();
            this.A = (Integer) parcel.readSerializable();
            this.C = (Integer) parcel.readSerializable();
            this.D = (Integer) parcel.readSerializable();
            this.E = (Integer) parcel.readSerializable();
            this.F = (Integer) parcel.readSerializable();
            this.G = (Integer) parcel.readSerializable();
            this.H = (Integer) parcel.readSerializable();
            this.K = (Integer) parcel.readSerializable();
            this.I = (Integer) parcel.readSerializable();
            this.J = (Integer) parcel.readSerializable();
            this.B = (Boolean) parcel.readSerializable();
            this.f14739v = (Locale) parcel.readSerializable();
            this.L = (Boolean) parcel.readSerializable();
        }
    }
}
