import exception.AllergyException;
import exception.Chocolate;
import exception.TooMuchChocolateException;

void main() {
    try {
        vanyaPogloschatelChocolada(Chocolate.SNEAKERS, 2);
        vanyaPogloschatelChocolada(Chocolate.BOUNTY, 1);
        vanyaPogloschatelChocolada(Chocolate.MARS, 10);
    } catch (TooMuchChocolateException | AllergyException e) {
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Vanya popil vody");
    }

}

public void vanyaPogloschatelChocolada(Chocolate chocolate, int count) throws AllergyException, TooMuchChocolateException {
    if (chocolate == Chocolate.BOUNTY) {
        throw new AllergyException("Allergiya: Vanya ne est " + Chocolate.BOUNTY.value);
    } else if (count > 3) {
        throw new TooMuchChocolateException("Too much!");
    } else {
        System.out.println("Vanya jret " + chocolate + " x" + count);
    }
}


//Задача: Ваня и аллергия 🍫
//
//Продолжим ваш код с vanyaPogloschatelChocolada. У Вани аллергия на BOUNTY, и больше 3 шоколадок за раз ему нельзя.
//
//Что сделать:
//
//        1. Создайте checked-исключение exception.AllergyException. Конструктор принимает сообщение.
//  2. Создайте unchecked-исключение exception.TooMuchChocolateException. Конструктор тоже принимает сообщение.
//        3. Измените метод, чтобы он принимал количество:
//void vanyaPogloschatelChocolada(exception.Chocolate chocolate, int count)
//     - если это BOUNTY, бросьте exception.AllergyException
//     - если count > 3, бросьте exception.TooMuchChocolateException
//     - иначе напечатайте Vanya jret <шоколадка> x<количество>
//  4. В exception.main вызовите метод три раза (вместо SNICKERS подойдёт любая другая шоколадка из вашего enum):
//vanyaPogloschatelChocolada(exception.Chocolate.SNICKERS, 2);
//vanyaPogloschatelChocolada(exception.Chocolate.BOUNTY, 1);
//vanyaPogloschatelChocolada(exception.Chocolate.SNICKERS, 10);
//Программа не должна упасть, и все три вызова должны выполниться. После каждого, успешного или нет, печатайте Vanya popil vody.
//
//Ожидаемый вывод:
//Vanya jret SNICKERS x2
//Vanya popil vody
//Allergiya: Vanya ne est BOUNTY
//Vanya popil vody
//Slishkom mnogo: 10
//Vanya popil vody
//
//Подсказки:
//        - От какого класса наследовать каждое исключение, видно из таблицы в прошлом ответе.
//  - Для строки, которая печатается в любом случае, есть специальный блок.
//        - Если обернуть все три вызова в один try, третий не выполнится. Подумайте, почему.
//
//Вопрос на понимание: какое из двух исключений компилятор заставит указать в throws, а какое нет?
//
//        Когда решите, напишите мне, и я проверю код в Collections.java.