package org.sopt;

import org.sopt.controller.MemberController;
import org.sopt.controller.dto.MemberCreateReq;
import org.sopt.domain.Gender;
import org.sopt.domain.Member;
import org.sopt.exception.DuplicateEmailException;
import org.sopt.repository.MemoryMemberRepository;
import org.sopt.service.MemberService;
import org.sopt.service.MemberServiceImpl;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        MemoryMemberRepository memberRepository = new MemoryMemberRepository();
        MemberService memberService = new MemberServiceImpl(memberRepository);
        MemberController memberController = new MemberController(memberService);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n✨ --- DIVE SOPT 회원 관리 서비스 --- ✨");
            System.out.println("---------------------------------");
            System.out.println("1️⃣. 회원 등록 ➕");
            System.out.println("2️⃣. ID로 회원 조회 🔍");
            System.out.println("3️⃣. 전체 회원 조회 📋");
            System.out.println("4️⃣. 종료 🚪");
            System.out.println("---------------------------------");
            System.out.print("메뉴를 선택하세요: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("등록할 회원 이름을 입력하세요: ");
                    String name = scanner.nextLine();
                    if (name.trim().isEmpty()) {
                        System.out.println("⚠️ 이름을 입력해주세요.");
                        continue;
                    }

                    System.out.print("등록할 회원 이메일을 입력하세요: ");
                    String email = scanner.nextLine();

                    System.out.print("생년월일을 입력하세요 예시_2000-01-04): ");
                    LocalDate birthDate;
                    try {
                        birthDate = LocalDate.parse(scanner.nextLine());
                    } catch (DateTimeParseException e) {
                        System.out.println("❌ 날짜 형식이 올바르지 않습니다. 예시_2000-01-04");
                        continue;
                    }

                    System.out.print("성별을 입력하세요 [MALE/FEMALE]: ");
                    Gender gender;
                    try {
                        gender = Gender.valueOf(scanner.nextLine().trim().toUpperCase());
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ 유효하지 않은 성별입니다. MALE/FEMALE 중 하나를 입력하세요.");
                        continue;
                    }

                    MemberCreateReq memberCreateReq = new MemberCreateReq(name, email, birthDate, gender);

                    try {
                        Long createdId= memberController.createMember(memberCreateReq);
                        System.out.println("✅ 회원 등록 완료 (ID: " + createdId + ")");
                    } catch (DuplicateEmailException e) {
                        System.out.println(e.getMessage());
                    } break;
                case "2":
                    System.out.print("조회할 회원 ID를 입력하세요: ");
                    try {
                        Long id = Long.parseLong(scanner.nextLine());
                        Optional<Member> foundMember = memberController.findMemberById(id);
                        if (foundMember.isPresent()) {
                            System.out.println("✅ 조회된 회원: ID=" + foundMember.get().getId()
                                    + ", 이름=" + foundMember.get().getName()
                                    + ", 이메일=" + foundMember.get().getEmail()
                                    + ", 생년월일=" + foundMember.get().getBirthDate()
                                    + ", 성별=" + foundMember.get().getGender());
                        } else {
                            System.out.println("⚠️ 해당 ID의 회원을 찾을 수 없습니다.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("❌ 유효하지 않은 ID 형식입니다. 숫자를 입력해주세요.");
                    }
                    break;
                case "3":
                    List<Member> allMembers = memberController.getAllMembers();
                    if (allMembers.isEmpty()) {
                        System.out.println("ℹ️ 등록된 회원이 없습니다.");
                    }
                    else {
                        System.out.println("--- 📋 전체 회원 목록 📋 ---");
                        for (Member member : allMembers) {
                            System.out.println("👤 ID=" + member.getId()
                                    + ", 이름=" + member.getName()
                                    + ", 이메일=" + member.getEmail()
                                    + ", 생년월일=" + member.getBirthDate()
                                    + ", 성별=" + member.getGender());
                        }
                        System.out.println("--------------------------");
                    }
                    break;
                case "4":
                    System.out.println("👋 서비스를 종료합니다. 안녕히 계세요!");
                    scanner.close();
                    return;
                default:
                    System.out.println("🚫 잘못된 메뉴 선택입니다. 다시 시도해주세요.");
            }
        }
    }
}