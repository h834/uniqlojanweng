package np;

import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: JsonUtil.java */
/* loaded from: classes2.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public static final long f24988a = TimeUnit.SECONDS.toNanos(1);

    public static void a(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!(list.get(i10) instanceof Map)) {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", list.get(i10), Integer.valueOf(i10), list));
            }
        }
    }

    public static Boolean b(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, str, map));
    }

    public static List c(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", obj, str, map));
    }

    public static List d(String str, Map map) {
        List c10 = c(str, map);
        if (c10 == null) {
            return null;
        }
        for (int i10 = 0; i10 < c10.size(); i10++) {
            if (!(c10.get(i10) instanceof String)) {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", c10.get(i10), Integer.valueOf(i10), c10));
            }
        }
        return c10;
    }

    public static Double e(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof String) {
            try {
                return Double.valueOf(Double.parseDouble((String) obj));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a double", obj, str));
            }
        }
        throw new IllegalArgumentException(String.format("value '%s' for key '%s' in '%s' is not a number", obj, str, map));
    }

    public static Integer f(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            Double d5 = (Double) obj;
            int intValue = d5.intValue();
            if (intValue == d5.doubleValue()) {
                return Integer.valueOf(intValue);
            }
            throw new ClassCastException("Number expected to be integer: " + d5);
        }
        if (obj instanceof String) {
            try {
                return Integer.valueOf(Integer.parseInt((String) obj));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
        }
        throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
    }

    public static Map g(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", obj, str, map));
    }

    public static String h(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", obj, str, map));
    }

    public static Long i(String str, Map map) {
        String h = h(str, map);
        if (h == null) {
            return null;
        }
        try {
            return Long.valueOf(k(h));
        } catch (ParseException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long j(int i10, long j10) {
        long j11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i11 = i10;
        long j12 = i11;
        long j13 = f24988a;
        boolean z14 = false;
        if (j12 > (-j13) && j12 < j13) {
            j11 = j10;
        } else {
            long j14 = j12 / j13;
            j11 = j10 + j14;
            if ((j10 ^ j14) < 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((j10 ^ j11) >= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10 | z11) {
                i11 = (int) (j12 % j13);
            } else {
                StringBuilder sb2 = new StringBuilder("overflow: checkedAdd(");
                sb2.append(j10);
                sb2.append(", ");
                throw new ArithmeticException(a2.p.j(sb2, j14, ")"));
            }
        }
        if (j11 > 0 && i11 < 0) {
            i11 = (int) (i11 + j13);
            j11--;
        }
        if (j11 < 0 && i11 > 0) {
            i11 = (int) (i11 - j13);
            j11++;
        }
        if (j11 >= -315576000000L && j11 <= 315576000000L) {
            long j15 = i11;
            if (j15 >= -999999999 && j15 < j13 && ((j11 >= 0 && i11 >= 0) || (j11 <= 0 && i11 <= 0))) {
                z12 = true;
                if (!z12) {
                    long nanos = TimeUnit.SECONDS.toNanos(j11);
                    long j16 = i11;
                    long j17 = nanos + j16;
                    if ((j16 ^ nanos) < 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((nanos ^ j17) >= 0) {
                        z14 = true;
                    }
                    if (!(z13 | z14)) {
                        return ((j17 >>> 63) ^ 1) + Long.MAX_VALUE;
                    }
                    return j17;
                }
                throw new IllegalArgumentException(String.format("Duration is not valid. See proto definition for valid values. Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. Nanos (%s) must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", Long.valueOf(j11), Integer.valueOf(i11)));
            }
        }
        z12 = false;
        if (!z12) {
        }
    }

    public static long k(String str) {
        boolean z10;
        String str2;
        int i10;
        if (!str.isEmpty() && str.charAt(str.length() - 1) == 's') {
            if (str.charAt(0) == '-') {
                str = str.substring(1);
                z10 = true;
            } else {
                z10 = false;
            }
            String substring = str.substring(0, str.length() - 1);
            int indexOf = substring.indexOf(46);
            if (indexOf != -1) {
                str2 = substring.substring(indexOf + 1);
                substring = substring.substring(0, indexOf);
            } else {
                str2 = "";
            }
            long parseLong = Long.parseLong(substring);
            if (str2.isEmpty()) {
                i10 = 0;
            } else {
                i10 = 0;
                for (int i11 = 0; i11 < 9; i11++) {
                    i10 *= 10;
                    if (i11 < str2.length()) {
                        if (str2.charAt(i11) >= '0' && str2.charAt(i11) <= '9') {
                            i10 = (str2.charAt(i11) - '0') + i10;
                        } else {
                            throw new ParseException("Invalid nanoseconds.", 0);
                        }
                    }
                }
            }
            if (parseLong >= 0) {
                if (z10) {
                    parseLong = -parseLong;
                    i10 = -i10;
                }
                try {
                    return j(i10, parseLong);
                } catch (IllegalArgumentException unused) {
                    throw new ParseException("Duration value is out of range.", 0);
                }
            }
            throw new ParseException("Invalid duration string: ".concat(str), 0);
        }
        throw new ParseException("Invalid duration string: ".concat(str), 0);
    }
}
