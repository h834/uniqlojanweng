package ca;

import aj.t;
import androidx.annotation.NonNull;
import ba.c;
import com.facebook.stetho.common.Utf8Charset;
import ea.l;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: CCTDestination.java */
/* loaded from: classes.dex */
public final class a implements l {

    /* renamed from: c, reason: collision with root package name */
    public static final String f7305c;

    /* renamed from: d, reason: collision with root package name */
    public static final Set<c> f7306d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f7307e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f7308f;

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f7309a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7310b;

    static {
        String W = t.W("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f7305c = W;
        String W2 = t.W("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String W3 = t.W("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f7306d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new c("proto"), new c("json"))));
        f7307e = new a(W, null);
        f7308f = new a(W2, W3);
    }

    public a(@NonNull String str, String str2) {
        this.f7309a = str;
        this.f7310b = str2;
    }

    @NonNull
    public static a a(@NonNull byte[] bArr) {
        String str = new String(bArr, Charset.forName(Utf8Charset.NAME));
        if (str.startsWith("1$")) {
            String[] split = str.substring(2).split(Pattern.quote("\\"), 2);
            if (split.length == 2) {
                String str2 = split[0];
                if (!str2.isEmpty()) {
                    String str3 = split[1];
                    if (str3.isEmpty()) {
                        str3 = null;
                    }
                    return new a(str2, str3);
                }
                throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
            }
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        throw new IllegalArgumentException("Version marker missing from extras");
    }

    public final byte[] b() {
        String str = this.f7309a;
        String str2 = this.f7310b;
        if (str2 == null && str == null) {
            return null;
        }
        Object[] objArr = new Object[4];
        objArr[0] = "1$";
        objArr[1] = str;
        objArr[2] = "\\";
        if (str2 == null) {
            str2 = "";
        }
        objArr[3] = str2;
        return String.format("%s%s%s%s", objArr).getBytes(Charset.forName(Utf8Charset.NAME));
    }
}
